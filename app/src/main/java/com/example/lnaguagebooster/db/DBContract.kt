package com.example.lnaguagebooster.db

//it is like a contract database that we say what is the name of tables, column and others
object DBContract {
    //we write a map to use it in database
    class WordEntity {
        companion object {
            val TABLE_NAME = "words"

            val COLUMN_KEYWORD = "keyword"
            val COLUMN_MEANING = "meaning"
            val COLUMN_STARED = "stared"
        }
    }
}
