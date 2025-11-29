package com.example.contact.viewmodel

import androidx.compose.runtime.Composable


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope

import com.example.contact.data.Contact
import com.example.contact.data.ContactRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import androidx.lifecycle.viewmodel.compose.viewModel


class ContactViewModel(private val repository: ContactRepository) : ViewModel() {
    val allContacts = repository.getAllContacts().flowOn(Dispatchers.IO)
    val favoriteContacts = repository.getFavoriteContacts().flowOn(Dispatchers.IO)

    private val _searchText = MutableStateFlow("")
    val searchText = _searchText.asStateFlow()

    private val _isSearching = MutableStateFlow(false)
    val isSearching = _isSearching.asStateFlow()


    val searchedContacts = searchText
        .debounce(300L)
        .distinctUntilChanged()
        .flatMapLatest { query ->
            if (query.isBlank()) {
                allContacts
            } else {
                repository.searchContacts(query)
            }
        }
        .flowOn(Dispatchers.Default)



    fun onSearchTextChange(text: String) {
        _searchText.value = text
    }
    fun onSearchStateChange(isSearching: Boolean) {
        _isSearching.value = isSearching
        if (!isSearching) {
            _searchText.value = ""
        }
    }
    fun addContact(contact: Contact) = viewModelScope.launch {
        repository.insertContact(contact)
    }
    fun updateContact(contact: Contact) = viewModelScope.launch {
        repository.updateContact(contact)
    }
    fun deleteContact(contact: Contact) = viewModelScope.launch {
        repository.deleteContact(contact)
    }
    fun toggleFavorite(contact: Contact) = viewModelScope.launch {
        val updated = contact.copy(isFavorite = !contact.isFavorite)
        repository.updateContact(updated)
    }
    suspend fun getContactById(contactId: Long): Contact? {
        return repository.getContactById(contactId)
    }

}
@Composable
fun rememberContactViewModel(repository: ContactRepository): ContactViewModel{
    return viewModel(factory = ContactViewModelFactory(repository))
}
class  ContactViewModelFactory(private  val repository: ContactRepository)  : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ContactViewModel::class.java)){
            @Suppress("UNCHECKED_CAST")
            return ContactViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknow ViewModel class")
    }
}