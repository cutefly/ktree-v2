package kr.co.kpcard.ktree.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import kr.co.kpcard.ktree.dao.PersonalEvaluationDao;
import kr.co.kpcard.ktree.domain.Employe;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@ActiveProfiles("local")
public class EmployeServiceTest {

    @MockitoBean
    private PersonalEvaluationDao personalEvaluationDao;

    @Autowired
    private EmployeService employeService;

    private Employe testEmploye;

    @BeforeEach
    void setUp() {
        testEmploye = Employe.builder()
                .employeId("testId")
                .name("Test Name")
                .pwd("password123")
                .useYn("Y")
                .teamCode(1)
                .divisionCode(1)
                .authLevel(1)
                .position(1)
                .build();
    }

    @Test
    @DisplayName("사원 조회 성공")
    void getEmploye_Success() {
        when(personalEvaluationDao.getUser("testId")).thenReturn(testEmploye);

        Employe foundEmploye = employeService.getEmploye("testId");

        assertNotNull(foundEmploye);
        assertEquals("testId", foundEmploye.getEmployeId());
        verify(personalEvaluationDao, times(1)).getUser("testId");
    }

    @Test
    @DisplayName("사원 조회 실패 - 사원 없음")
    void getEmploye_NotFound() {
        when(personalEvaluationDao.getUser("nonExistentId")).thenReturn(null);

        Employe foundEmploye = employeService.getEmploye("nonExistentId");

        assertNull(foundEmploye);
        verify(personalEvaluationDao, times(1)).getUser("nonExistentId");
    }

    @Test
    @DisplayName("사원 추가 성공")
    void addEmploye_Success() {
        log.info("db password : {}", System.getProperty("SPRING_PROFILES_ACTIVE"));
        when(personalEvaluationDao.addUser(any(Employe.class))).thenReturn(true);

        boolean result = employeService.addEmploye(testEmploye);

        assertTrue(result);
        verify(personalEvaluationDao, times(1)).addUser(testEmploye);
    }

    @Test
    @DisplayName("사원 추가 실패")
    void addEmploye_Failure() {
        when(personalEvaluationDao.addUser(any(Employe.class))).thenReturn(false);

        boolean result = employeService.addEmploye(testEmploye);

        assertFalse(result);
        verify(personalEvaluationDao, times(1)).addUser(testEmploye);
    }

    @Test
    @DisplayName("사원 추가 실패 - 예외 발생")
    void addEmploye_Exception() {
        doThrow(new RuntimeException("DB Error")).when(personalEvaluationDao).addUser(any(Employe.class));

        boolean result = employeService.addEmploye(testEmploye);

        assertFalse(result);
        verify(personalEvaluationDao, times(1)).addUser(testEmploye);
    }

    @Test
    @DisplayName("사원 수정 성공")
    void updateEmploye_Success() {
        when(personalEvaluationDao.updateUser(any(Employe.class))).thenReturn(true);

        boolean result = employeService.updateEmploye(testEmploye);

        assertTrue(result);
        verify(personalEvaluationDao, times(1)).updateUser(testEmploye);
    }

    @Test
    @DisplayName("사원 수정 실패")
    void updateEmploye_Failure() {
        when(personalEvaluationDao.updateUser(any(Employe.class))).thenReturn(false);

        boolean result = employeService.updateEmploye(testEmploye);

        assertFalse(result);
        verify(personalEvaluationDao, times(1)).updateUser(testEmploye);
    }

    @Test
    @DisplayName("사원 수정 실패 - 예외 발생")
    void updateEmploye_Exception() {
        doThrow(new RuntimeException("DB Error")).when(personalEvaluationDao).updateUser(any(Employe.class));

        boolean result = employeService.updateEmploye(testEmploye);

        assertFalse(result);
        verify(personalEvaluationDao, times(1)).updateUser(testEmploye);
    }
}
