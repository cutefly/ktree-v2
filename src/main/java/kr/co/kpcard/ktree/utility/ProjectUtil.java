package kr.co.kpcard.ktree.utility;

import java.util.Date;
import java.util.List;

import kr.co.kpcard.ktree.domain.ProjectScore;
import kr.co.kpcard.ktree.domain.ResultProjectScore;
import kr.co.kpcard.ktree.enums.Status;
import lombok.extern.slf4j.Slf4j;

/**
 * Project 관련 유틸리티 클래스
 */
@Slf4j
public class ProjectUtil {

        /*
         * // 평가권한자 여부
         * public static boolean calcUseAuth(String sessionId, ResultProjectScore
         * resultProjectScore) {
         * boolean useAuth = false;
         * if (sessionId.equals(resultProjectScore.getEmployeId()) &&
         * resultProjectScore.getStatus() == 0) {
         * useAuth = true;
         * } else if (sessionId.equals(resultProjectScore.getConfirm1()) &&
         * resultProjectScore.getStatus() == 1) {
         * useAuth = true;
         * } else if (sessionId.equals(resultProjectScore.getConfirm2()) &&
         * resultProjectScore.getStatus() == 2) {
         * useAuth = true;
         * }
         * return useAuth;
         * }
         * 
         * // 이의제기권한자 여부
         * public static boolean calcUseDissent(String sessionId,
         * ResultProjectScore resultProjectScore) {
         * 
         * boolean useDissent = false;
         * 
         * if (sessionId.equals(resultProjectScore.getEmployeId()) &&
         * resultProjectScore.getStatus() >= 3) {
         * useDissent = true;
         * } else if (sessionId.equals(resultProjectScore.getConfirm1()) &&
         * resultProjectScore.getStatus() == 4) {
         * useDissent = true;
         * } else if (sessionId.equals(resultProjectScore.getConfirm2()) &&
         * resultProjectScore.getStatus() == 5) {
         * useDissent = true;
         * } else if ((sessionId.equals(resultProjectScore.getEmployeId()) ||
         * sessionId.equals(resultProjectScore.getConfirm1()) ||
         * sessionId.equals(resultProjectScore.getConfirm2())) &&
         * resultProjectScore.getStatus() == 6) {
         * useDissent = true;
         * }
         * return useDissent;
         * }
         */

        /**
         * 평가 권한 레벨을 계산합니다.
         * 
         * @param sessionId          현재 세션 ID.
         * @param resultProjectScore 프로젝트 점수 결과.
         * @return 평가 권한 레벨 (1: 1차 평가자, 2: 2차 평가자, 0: 본인평가).
         */
        public static int calcConfirmLevel(String sessionId, ResultProjectScore resultProjectScore) {
                int confirmLevel = 0;

                confirmLevel = (sessionId.equals(resultProjectScore.getConfirm1())) ? 1
                                : (sessionId.equals(resultProjectScore.getConfirm2())) ? 2 : 0;

                return confirmLevel;
        }

        /**
         * 평가 가능 여부를 확인합니다.
         * 
         * @param sessionId          현재 세션 ID.
         * @param resultProjectScore 프로젝트 점수 결과.
         * @return 평가 가능하면 true, 그렇지 않으면 false.
         */
        public static boolean calcEvaluable(String sessionId, ResultProjectScore resultProjectScore) {
                boolean evaluable = false;

                // 본인평가
                boolean condition0 = sessionId.equals(resultProjectScore.getEmployeId())
                                && (resultProjectScore.getStatus() == Status.NOT_SET.getCode());
                // 1차평가자이며 본인평가 완료
                boolean condition1 = sessionId.equals(resultProjectScore.getConfirm1())
                                && (resultProjectScore.getStatus() == Status.SELF_SET_COMPLETE.getCode());
                // 2차평가자이며 1차평가 완료
                boolean condition2 = sessionId.equals(resultProjectScore.getConfirm2())
                                && (resultProjectScore.getStatus() == Status.FIRST_EVAL_COMPLETE.getCode());

                // 어파피 status가 3 이상이면 평가 불가
                // evaluable = (condition0 || condition1 || condition2) &&
                // (resultProjectScore.getStatus() < 3);
                evaluable = condition0 || condition1 || condition2;
                return evaluable;
        }

        /**
         * 이의 제기 가능 여부를 확인합니다.
         * 
         * @param sessionId          현재 세션 ID.
         * @param resultProjectScore 프로젝트 점수 결과.
         * @return 이의 제기 가능하면 true, 그렇지 않으면 false.
         */
        public static boolean calcDissentable(String sessionId, ResultProjectScore resultProjectScore) {
                boolean dissentable = false;

                boolean condition0 = sessionId.equals(resultProjectScore.getEmployeId())
                                && (resultProjectScore.getStatus() >= Status.SECOND_EVAL_COMPLETE.getCode());
                boolean condition1 = sessionId.equals(resultProjectScore.getConfirm1())
                                && (resultProjectScore.getStatus() == Status.SELF_SET_COMMENT.getCode());
                boolean condition2 = sessionId.equals(resultProjectScore.getConfirm2())
                                && (resultProjectScore.getStatus() == Status.FIRST_EVAL_COMMENT.getCode());
                boolean condition3 = (sessionId.equals(resultProjectScore.getEmployeId())
                                || sessionId.equals(resultProjectScore.getConfirm1())
                                || sessionId.equals(resultProjectScore.getConfirm2()))
                                && (resultProjectScore.getStatus() == Status.SECOND_EVAL_COMMENT.getCode());

                dissentable = condition0 || condition1 || condition2 || condition3;

                return dissentable;
        }

        /**
         * 지정된 직원의 프로젝트 점수를 계산합니다.
         * 
         * @param employeId     직원 ID.
         * @param scoreHistList 프로젝트 점수 이력 목록.
         * @return 직원의 점수 목록 (8개의 float 값).
         */
        public static List<Float> calcMyScores(String employeId, List<ProjectScore> scoreHistList) {
                List<Float> myScores = List.of(0f, 0f, 0f, 0f, 0f, 0f, 0f, 0f);

                for (ProjectScore scoreHist : scoreHistList) {
                        if (employeId.equals(scoreHist.getEmployeId())) {
                                myScores = List.of(scoreHist.getScore1(), scoreHist.getScore2(), scoreHist.getScore3(),
                                                scoreHist.getScore4(), scoreHist.getScore5(), scoreHist.getScore6(),
                                                scoreHist.getScore7(), scoreHist.getScore8());
                                break;
                        }
                }
                return myScores;
        }
}