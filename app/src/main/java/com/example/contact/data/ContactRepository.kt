package com.example.contact.data



class ContactRepository(private val dao: ContactDao) {
    fun getAllContacts() = dao.getAllContacts()
    fun getFavoriteContacts() = dao.getFavoriteContacts()
    fun searchContacts(query: String) = dao.searchContacts(query)
    suspend fun insertContact(contact: Contact) = dao.insertContact(contact)
    suspend fun updateContact(contact: Contact) = dao.updateContact(contact)
    suspend fun deleteContact(contact: Contact) =dao.deleteContact(contact)
    suspend fun getContactById(contactId: Long): Contact? {
        return dao.getContactById(contactId)
    }


}