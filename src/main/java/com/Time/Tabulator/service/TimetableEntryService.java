package com.Time.Tabulator.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.Time.Tabulator.entity.TimetableEntry;
import com.Time.Tabulator.repository.TimetableEntryRepository;

@Service
public class TimetableEntryService {

    private static final Logger logger = LoggerFactory.getLogger(TimetableEntryService.class);

    private final TimetableEntryRepository timetableEntryRepository;
    private final SubjectClassMappingService subjectClassMappingService;

    public TimetableEntryService(
            TimetableEntryRepository timetableEntryRepository,
            SubjectClassMappingService subjectClassMappingService) {
        this.timetableEntryRepository = timetableEntryRepository;
        this.subjectClassMappingService = subjectClassMappingService;
    }

    public List<TimetableEntry> getAllTimetableEntries() {
        return timetableEntryRepository.findAll();
    }

    public List<TimetableEntry> getTimetableByClassId(Integer classId) {
        logger.info("Getting timetable for classId: {}", classId);
        return timetableEntryRepository.findByAcademicClass_Id(classId);
    }

    public List<TimetableEntry> getPublishedTimetableByClassId(Integer classId) {
        logger.info("Getting published timetable for classId: {}", classId);
        List<TimetableEntry> entries = timetableEntryRepository.findByAcademicClass_IdAndIsPublished(classId, true);
        logger.info("Found {} published entries", entries.size());
        return entries;
    }

    public List<TimetableEntry> getTimetableByFacultyId(Integer facultyId) {
        return timetableEntryRepository.findByFaculty_Id(facultyId);
    }

    public List<TimetableEntry> getPersonalFacultyTimetable(Integer facultyId) {
        logger.info("Getting personal timetable for facultyId: {}", facultyId);
        List<TimetableEntry> entries =
                timetableEntryRepository.findByFaculty_IdOrderByDayAscTimeSlot_IdAsc(facultyId);
        logger.info("Found {} entries for faculty {}", entries.size(), facultyId);
        return entries;
    }

    public List<TimetableEntry> getEntriesByClassId(Integer classId) {
        logger.info("Getting entries for classId: {}", classId);
        return timetableEntryRepository.findByAcademicClass_IdOrderByDayAscTimeSlot_IdAsc(classId);
    }

    public TimetableEntry getTimetableEntryById(Integer id) {
        return timetableEntryRepository.findById(id).orElse(null);
    }

    public TimetableEntry saveTimetableEntry(TimetableEntry timetableEntry) {
        return timetableEntryRepository.save(timetableEntry);
    }

    public void deleteTimetableEntry(Integer id) {
        TimetableEntry entry = timetableEntryRepository.findById(id).orElse(null);
        if (entry != null) {
            subjectClassMappingService.decrementLectures(
                    entry.getAcademicClass(),
                    entry.getSubject(),
                    entry.getFaculty()
            );
        }
        timetableEntryRepository.deleteById(id);
    }

    public void publishTimetableByClassId(Integer classId) {
        logger.info("Publishing timetable for classId: {}", classId);
        List<TimetableEntry> entries = timetableEntryRepository.findByAcademicClass_Id(classId);
        logger.info("Found {} entries to publish", entries.size());
        for (TimetableEntry entry : entries) {
            entry.setPublished(true);
            timetableEntryRepository.save(entry);
        }
        logger.info("All entries published successfully");
    }

    public String saveEntryWithValidation(TimetableEntry entry) {

        Integer classId = entry.getAcademicClass() != null ? entry.getAcademicClass().getId() : null;
        Integer facultyId = entry.getFaculty() != null ? entry.getFaculty().getId() : null;
        String day = entry.getDay();
        Integer slotId = entry.getTimeSlot() != null ? entry.getTimeSlot().getId() : null;

        if (classId == null || slotId == null || day == null) {
            return "Missing required fields";
        }

        List<TimetableEntry> classConflicts =
                timetableEntryRepository.findByAcademicClass_IdAndDayAndTimeSlot_Id(classId, day, slotId);

        if (!classConflicts.isEmpty()) {
            boolean groupConflict = classConflicts.stream().anyMatch(c ->
                    (c.getGroupCode() == null && entry.getGroupCode() == null) ||
                    (c.getGroupCode() != null && c.getGroupCode().equals(entry.getGroupCode()))
            );
            if (groupConflict) {
                return "Slot already booked for this class";
            }
        }

        if (facultyId != null) {
            List<TimetableEntry> facultyConflicts =
                    timetableEntryRepository.findByFaculty_IdAndDayAndTimeSlot_Id(facultyId, day, slotId);

            if (!facultyConflicts.isEmpty()) {
                boolean sameSubject = facultyConflicts.stream().anyMatch(c ->
                        c.getSubject() != null && entry.getSubject() != null &&
                        c.getSubject().getId().equals(entry.getSubject().getId())
                );
                if (!sameSubject) {
                    return "Faculty already busy in another class at this time";
                }
            }
        }

        Integer maxId = timetableEntryRepository.findAll().stream()
                .map(TimetableEntry::getId)
                .filter(i -> i != null)
                .max(Integer::compareTo)
                .orElse(0);
        entry.setId(maxId + 1);

        timetableEntryRepository.save(entry);

        subjectClassMappingService.incrementLectures(
                entry.getAcademicClass(),
                entry.getSubject(),
                entry.getFaculty()
        );

        return "Entry saved successfully";
    }

    public String updateEntryWithValidation(Integer id, TimetableEntry entry) {

        TimetableEntry existing = timetableEntryRepository.findById(id).orElse(null);
        if (existing == null) {
            return "Entry not found";
        }

        Integer classId = entry.getAcademicClass() != null ? entry.getAcademicClass().getId() : null;
        Integer facultyId = entry.getFaculty() != null ? entry.getFaculty().getId() : null;
        String day = entry.getDay();
        Integer slotId = entry.getTimeSlot() != null ? entry.getTimeSlot().getId() : null;

        if (classId == null || slotId == null || day == null) {
            return "Missing required fields";
        }

        List<TimetableEntry> classConflicts =
                timetableEntryRepository.findByAcademicClass_IdAndDayAndTimeSlot_Id(classId, day, slotId);

        boolean classConflict = classConflicts.stream().anyMatch(c ->
                !c.getId().equals(id) &&
                ((c.getGroupCode() == null && entry.getGroupCode() == null) ||
                 (c.getGroupCode() != null && c.getGroupCode().equals(entry.getGroupCode())))
        );

        if (classConflict) {
            return "Slot already booked for this class";
        }

        if (facultyId != null) {
            List<TimetableEntry> facultyConflicts =
                    timetableEntryRepository.findByFaculty_IdAndDayAndTimeSlot_Id(facultyId, day, slotId);

            boolean facultyConflict = facultyConflicts.stream().anyMatch(c ->
                    !c.getId().equals(id) &&
                    !(c.getSubject() != null && entry.getSubject() != null &&
                      c.getSubject().getId().equals(entry.getSubject().getId()))
            );

            if (facultyConflict) {
                return "Faculty already busy in another class at this time";
            }
        }

        // Decrement old mapping
        subjectClassMappingService.decrementLectures(
                existing.getAcademicClass(),
                existing.getSubject(),
                existing.getFaculty()
        );

        existing.setAcademicClass(entry.getAcademicClass());
        existing.setDay(entry.getDay());
        existing.setTimeSlot(entry.getTimeSlot());
        existing.setSubject(entry.getSubject());
        existing.setFaculty(entry.getFaculty());
        existing.setGroupCode(entry.getGroupCode());
        existing.setLabRoom(entry.getLabRoom());

        timetableEntryRepository.save(existing);

        // Increment new mapping
        subjectClassMappingService.incrementLectures(
                entry.getAcademicClass(),
                entry.getSubject(),
                entry.getFaculty()
        );

        return "Entry updated successfully";
    }
}