package com.sargis.khlopuzyan.interview_2027.enum_vs_sealed

sealed class HttpErrorSealedClass(val code: Int) {
    data class Unauthorized(val reason: String) : HttpErrorSealedClass(401)
    object NitFound : HttpErrorSealedClass(404)

    fun anySealedClassFunction() {

    }
}

sealed interface HttpErrorSealedInterface {
    data class Unauthorized(val reason: String) : HttpErrorSealedInterface//(401) - error - cant have construction
    object NitFound : HttpErrorSealedInterface//(404) - error - cant have construction

    fun anySealedClassFunction() {

    }
}