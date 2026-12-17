package com.sargis.khlopuzyan.interview_2027.inline_noinline_crossinline_reified

private fun main() {
    saveAllData("Sagar", "Android", "X", "B")
}

private fun saveAllData(vararg data: String) {
    for (item in data) {
        checkValidity(item, {
            if (item.startsWith("S")) return@checkValidity
            if (item.startsWith("A")) return
            save(item)
        }, {
            if (item.startsWith("S")) return@checkValidity
//            if (item.startsWith("A")) return // error - No Local Return
        }, {
            if (item.startsWith("S")) return@checkValidity
//            if (item.startsWith("A")) return // error - No Local Return
        })
    }
}

private inline fun checkValidity(
    item: String,
    onInlineSuccess: () -> Unit,
    noinline onNoinlineError: () -> Unit,
    crossinline onCrossinlineSuccess: () -> Unit
) {
    if (item.length > 3) {
        println("$item is valid")
        onInlineSuccess()
        println("$item valid Success called")
    } else {
        println("$item is invalid")
//        // inline
//        val x1 = onInlineSuccess // error
//        otherNoinlineFunction(onInlineSuccess) // error
//        otherInlineFunction(onInlineSuccess) // success
//        val y1 = {
//            onInlineSuccess()  // error
//        }

//        // noinline
//        val x2 = onNoinlineError // success
//        otherNoinlineFunction(onNoinlineError) // success
//        otherInlineFunction(onNoinlineError) // success
//        val y2 = {
//            onNoinlineError()  // success
//        }

//        // crossinline
//        val x3 = onCrossinlineSuccess // error
//        otherNoinlineFunction(onCrossinlineSuccess) // error
//        otherInlineFunction(onCrossinlineSuccess) // success
//        val y3 = {
//            onCrossinlineSuccess()  // success
//        }

        // reified
        myGenericFunction<String>(String::class.java)
        myGenericFunction(String::class.java)
        myGenericFunction<Int>(Int::class.java)
        myGenericFunction(Int::class.java)
    }
}

private fun save(item: String) {
    println("$item saved")
}

private inline fun otherInlineFunction(lambda: () -> Unit) {

}

private fun otherNoinlineFunction(lambda: () -> Unit) {

}

private inline fun <reified T> myGenericFunction(c: Class<T>) {
    println("${T::class.java.name}")
}