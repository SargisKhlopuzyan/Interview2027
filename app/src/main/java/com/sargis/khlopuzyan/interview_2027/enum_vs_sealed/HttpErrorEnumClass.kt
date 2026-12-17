package com.sargis.khlopuzyan.interview_2027.enum_vs_sealed

enum class HttpErrorEnumClass(val code: Int) {
    Unauthorized(401),
    NitFound(404);

    fun anyEnumFunction() {

    }
}