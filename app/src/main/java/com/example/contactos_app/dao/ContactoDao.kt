package com.example.contactos_app.dao

import androidx.room.*
import com.example.contactos_app.data.Contacto

@Dao
interface ContactoDao {

    @Query("SELECT * FROM contactos ORDER BY nombre ASC")
    fun obtenerContactos(): List<Contacto>

    @Query("SELECT * FROM contactos WHERE id = :id")
    fun obtenerContacto(id: Int): Contacto

    @Insert
    fun insertar(contacto: Contacto)

    @Update
    fun actualizar(contacto: Contacto)

    @Delete
    fun eliminar(contacto: Contacto)

}

