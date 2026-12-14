package com.ute.techdash.notificaciones

import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.tasks.await

// Nota: se quito el parametro PreferenciasRepository del tutorial porque no se usaba
// y obligaba a tener esa clase (y su paquete) exactamente igual que en el tutorial.
class TokenFcmRepository {

    // Obtener token actual
    suspend fun obtenerToken(): String? {
        return try {
            FirebaseMessaging.getInstance().token.await()
        } catch (e: Exception) {
            null
        }
    }

    // Suscribirse a un topic (broadcast a grupos de usuarios)
    suspend fun suscribirA(topic: String) {
        try {
            FirebaseMessaging.getInstance().subscribeToTopic(topic).await()
            println("Suscrito al topic: $topic")
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun desuscribirDe(topic: String) {
        try {
            FirebaseMessaging.getInstance().unsubscribeFromTopic(topic).await()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
