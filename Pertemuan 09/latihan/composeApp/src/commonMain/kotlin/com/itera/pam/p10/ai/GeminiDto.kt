package com.itera.pam.p10.ai

import com.itera.pam.p10.GEMINI_BASE_URL
import com.itera.pam.p10.GEMINI_MODEL
import kotlinx.serialization.Serializable

@Serializable
data class Part(val text: String = "")

@Serializable
data class Content(val parts: List<Part> = emptyList())

@Serializable
data class Candidate(val content: Content = Content())

@Serializable
data class GeminiResponse(val candidates: List<Candidate> = emptyList())

@Serializable
data class GenerationConfig(
    val responseMimeType: String,
    val responseSchema: Skema,
)

@Serializable
data class GeminiRequest(
    val contents: List<Content>,
    val generationConfig: GenerationConfig,
)

val URL_GEMINI_SARAN: String
    get() = "$GEMINI_BASE_URL/$GEMINI_MODEL:generateContent"

fun permintaan(prompt: String) = GeminiRequest(
    contents = listOf(Content(parts = listOf(Part(text = prompt)))),
    generationConfig = GenerationConfig(
        responseMimeType = "application/json",
        responseSchema = SKEMA_SARAN,
    ),
)
