package com.josmig.telegram_bot_orchestrator.verifyBot.util.constants;

public class CallbackConstants {

  private CallbackConstants() {
  }

  // CALLBACKS QUIZ
  public static final String START_QUIZ = "INICIAR_CUESTIONARIO";
  public static final String QUIZ_ANSWER_PREFIX = "QUIZ_ANSWER:";
  public static final String QUIZ_TRUE = "TRUE";
  public static final String QUIZ_FALSE = "FALSE";
  public static final String BACK_TO_MENU = "BACK_TO_MENU";

  // CALLBACKS GUIDE
  public static final String GUIDE_1 = "GUIDE_1";
  public static final String GUIDE_2 = "GUIDE_2";
  public static final String GUIDE_3 = "GUIDE_3";
  public static final String GUIDE_4 = "GUIDE_4";
  public static final String GUIDE_5 = "GUIDE_5";
  public static final String GUIDE_PREFIX = "GUIDE_";

  // CALLBACKS SURVEY
  public static final String SURVEY = "SURVEY";
  public static final String VERY_SATISFIED = "VERY_SATISFIED";
  public static final String SATISFIED = "SATISFIED";
  public static final String NEUTRAL = "NEUTRAL";
  public static final String UNSATISFIED = "UNSATISFIED";

  // CALLBACKS REGISTRATION
  public static final String OPEN_NAME_SETTINGS = "ENTER_NAME_ACCEPT";

  // CALLBACKS VERIFICATION
  public static final String VERIFY_NEWS = "VERIFICAR_NOTICIA";

  public static String guide(int number) {
    return GUIDE_PREFIX + number;
  }

  public static String quizAnswer(Long newsId, boolean answer) {
    return QUIZ_ANSWER_PREFIX + newsId + ":" + (answer ? QUIZ_TRUE : QUIZ_FALSE);
  }
}
