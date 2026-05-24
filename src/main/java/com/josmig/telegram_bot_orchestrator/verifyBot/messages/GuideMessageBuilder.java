//package com.josmig.telegram_bot_orchestrator.verifyBot.messages;
//
//import org.springframework.stereotype.Component;
//import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
//import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
//
//import java.io.Serializable;
//import java.util.List;
//
//@Component
//public class GuideMessageBuilder {
//
//  public List<PartialBotApiMethod<? extends Serializable>> buildGuide1(User user) {
//
//    SendMessage descriptionGuide = TelegramMessageBuilder.forUser(user)
//      .withText("En esta guía puedes aprender diferentes formas de como identificar noticias falsas.")
//      .build();
//
//    SendMessage guide = TelegramMessageBuilder.forUser(user)
//      .withText("""
//        🔍 1. Analiza la Fuente de la Noticia
//        ☑️ Revisa quién publica la información
//        ☑️ Cuidado con los sitios poco conocidos
//        ☑️ Busca la fuente original
//        """
//      )
//      .build();
//
//    SendMessage sources = TelegramMessageBuilder.forUser(user)
//      .withText("""
//        1. 🏆 Medios con mayor confianza según un estudio de Reuters Institute
//           RPP Noticias: Obtuvo un 63% de confianza, consolidándose como el medio más confiable por tercer año consecutivo.
//           Diario Oficial El Peruano: Alcanzó un 51% de confianza, siendo una fuente oficial de información gubernamental.
//        2. 📰 Medios tradicionales
//           El Comercio: Fundado en 1839, es uno de los diarios más antiguos y de mayor circulación en Perú.
//           Agencia Andina: Es la agencia oficial de noticias del Estado peruano, proporcionando información sobre diversos temas nacionales.
//        3. 🔍 Medios independientes y de investigación
//           Ojo Público: Enfocado en el periodismo de investigación, aborda temas de derechos humanos, corrupción y medio ambiente.
//           Convoca: Especializado en periodismo de datos e investigación, ofrece herramientas como Convoca Verifica para la verificación de información.\s
//           Wayka: Medio digital sin fines de lucro que promueve los derechos humanos y la justicia social, financiado por donaciones internacionales.
//        """
//      )
//      .withReplyMarkup(MenuBuilder.guide(2))
//      .build();
//
//    return List.of(descriptionGuide, guide, sources);
//  }
//
//  public List<PartialBotApiMethod<? extends Serializable>> buildGuide2(User user) {
//    SendMessage guide = TelegramMessageBuilder.forUser(user)
//      .withText("""
//        📌 2. Examina el Titular
//        ⚠️ Las noticias falsas suelen tener títulos sensacionalistas o alarmistas.
//        📺 Características del sensacionalismo en noticieros peruanos
//        Enfoque en el morbo: Se prioriza la exposición de detalles escabrosos o violentos, buscando generar una reacción emocional en la audiencia.
//
//        Exageración de hechos: Los eventos se presentan de manera amplificada, a veces distorsionando la realidad para aumentar su impacto.
//
//        Uso de titulares llamativos: Se emplean frases impactantes o alarmistas que, en ocasiones, no reflejan con precisión el contenido de la noticia.
//
//        Falta de contexto: Las noticias se presentan sin un análisis profundo o sin considerar el trasfondo de los hechos, lo que puede llevar a interpretaciones erróneas.
//        """
//      )
//      .build();
//
//    SendMessage titles = TelegramMessageBuilder.forUser(user)
//      .withText("""
//        Diario Trome (prensa popular)
//        🟠 “¡Mató a su mujer por una salchipapa!”
//        → Sensacionalista por trivializar un feminicidio al enfocarse en un detalle irrelevante y llamativo.
//
//        La Karibeña
//        🔴 “¡Bestia humana quemó viva a jovencita por celos!”
//        → Lenguaje emocional extremo (“bestia humana”, “quemó viva”) para causar impacto.
//
//        Diario Ojo
//        🟡 “‘Bruja’ asegura que el Apocalipsis está cerca”
//        → Mezcla de superstición y exageración sin sustento, común en notas de pseudociencia o espectáculo.
//
//        Extra
//        🟣 “¡Se lo tragó la tierra! Niño desaparece en su casa embrujada”
//        → Titular fantasioso que busca asombro, propio de notas amarillistas.
//
//        Willax TV (en el contexto de protestas de 2020)
//        🔵 “Violentos manifestantes con armas caseras” (acompañado de imágenes falsas de otro país)
//        → Sensacionalista y desinformativo: genera alarma sin verificar fuentes.
//        """)
//      .withReplyMarkup(MenuBuilder.guide(3))
//      .build();
//
//    return List.of(guide, titles);
//  }
//
//  public List<PartialBotApiMethod<? extends Serializable>> buildGuide3(User user) {
//    SendMessage guide = TelegramMessageBuilder.forUser(user)
//      .withText("""
//        📸 3. Revisa Imágenes y Videos
//        🌎 Las imágenes pueden estar sacadas de contexto o editadas.
//        """
//      )
//      .build();
//
//    SendMessage redirectionGoogle = TelegramMessageBuilder.forUser(user)
//      .withText("Google images")
//      .withReplyMarkup(MenuBuilder.guide(4))
//      .build();
//
//    return List.of(guide, redirectionGoogle);
//  }
//
//  public List<PartialBotApiMethod<? extends Serializable>> buildGuide4(User user) {
//    SendMessage guide = TelegramMessageBuilder.forUser(user)
//      .withText("""
//        🛑 4. Ten Cuidado con los Mensajes Virales
//        📩 Las fake news se difunden por Redes sociales (WhatsApp, Facebook, Twitter).
//
//        🎯 Características comunes de las cadenas de fake news
//        No citan fuentes verificables.
//
//        Usan frases como: “pásalo a todos”, “esto te lo ocultan”, “mensaje de un médico”, etc.
//
//        Contienen errores gramaticales o formatos improvisados.
//
//        Apelan al miedo, conspiración o milagro.
//        """)
//      .build();
//
//    SendMessage examplesText = TelegramMessageBuilder.forUser(user)
//      .withText("""
//        🧪 1. Cura del COVID-19 con remedios caseros (2020)
//        Mensaje en WhatsApp:
//
//        “URGENTE: Un doctor del Hospital Rebagliati dice que si tomas agua caliente con limón y bicarbonato cada 2 horas, matas el coronavirus antes de que llegue a los pulmones. ¡Pásalo a todos tus contactos, esto está siendo censurado por las farmacéuticas!”
//
//        🔴 Falso: No hay evidencia científica de que ese remedio cure el COVID-19. Tampoco existe el supuesto médico citado.
//
//        🛑 2. Toque de queda falso
//        Mensaje en grupos de Facebook durante protestas:
//
//        “¡ATENCIÓN! A partir de esta noche habrá toque de queda desde las 6:00 p.m. en todo Lima. Quien salga será detenido sin excepción. ¡Difunde para proteger a los tuyos!”
//
//        🔴 Falso o manipulado: Se difundió sin respaldo oficial, generando pánico y desinformación.
//
//        💉 3. Vacunas con chips o metales
//        Mensaje viral en Telegram:
//
//        “No te pongas la vacuna de Pfizer. Tiene un microchip que controlará tu cuerpo con 5G. Lo dijo un médico alemán que fue asesinado por decir la verdad.”
//
//        🔴 Falso: Teoría conspirativa sin fundamento, con uso de miedo y afirmaciones falsas sobre tecnología 5G y control mental.
//
//        🧼 4. Vinagre o eucalipto contra virus
//        Cadena popular en WhatsApp Perú:
//
//        “Pon a hervir hojas de eucalipto con vinagre blanco y haz vapores. Así matas el virus del aire. Esta receta la usan los doctores del Hospital Loayza y no lo quieren contar porque las clínicas perderían millones.”
//
//        🔴 Falso: No hay evidencia científica de que esto prevenga infecciones respiratorias por virus como COVID-19.
//        """
//      )
//      .build();
//
//    SendMessage returnMessage = TelegramMessageBuilder.forUser(user)
//      .withText("🎉 ¡Has terminado la guía!.")
//      .withReplyMarkup(MenuBuilder.backToMainMenuButton())
//      .build();
//
//    return List.of(guide, examplesText, returnMessage);
//  }
//}