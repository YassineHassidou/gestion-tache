package ma.yassine.logo

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import android.widget.Spinner
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity

// Classe pour représenter une tâche
data class Tache(
    val nom: String,
    val description: String,
    val date: String,
    val statut: String,
    val categorie: String
)

class MainActivity : AppCompatActivity() {

    // Déclarer les variables pour les vues
    private lateinit var editTextNom: EditText
    private lateinit var editTextDescription: EditText
    private lateinit var editTextDate: EditText
    private lateinit var spinnerStatut: Spinner
    private lateinit var editTextCategorie: EditText
    private lateinit var buttonAjouter: Button
    private lateinit var buttonGetTache: Button

    // Liste pour stocker toutes les tâches
    private val listeTaches = mutableListOf<Tache>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        println("Hello")
        // Initialiser les vues
        editTextNom = findViewById(R.id.editTextText)
        editTextDescription = findViewById(R.id.editTextText2)
        editTextDate = findViewById(R.id.editTextText3)
        spinnerStatut = findViewById(R.id.spinnerStatut)
        editTextCategorie = findViewById(R.id.editTextText5)
        buttonAjouter = findViewById(R.id.buttonAdd)
        buttonGetTache = findViewById(R.id.buttonGetTache)

        // Configurer le Spinner avec les options
        configurerSpinner()

        // Ajouter les listeners
        buttonAjouter.setOnClickListener {
            ajouterTache()
        }

        buttonGetTache.setOnClickListener {
            afficherDerniereTache()
        }
    }

    // Configurer le Spinner avec les statuts
    private fun configurerSpinner() {
        val statuts = arrayOf("Début", "En cours", "Terminé")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, statuts)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerStatut.adapter = adapter
    }

    // Fonction pour ajouter une tâche
    private fun ajouterTache() {
        val nom = editTextNom.text.toString().trim()
        val description = editTextDescription.text.toString().trim()
        val date = editTextDate.text.toString().trim()
        val statut = spinnerStatut.selectedItem.toString()
        val categorie = editTextCategorie.text.toString().trim()

        // Vérifier si les champs obligatoires sont remplis
        if (nom.isEmpty()) {
            Toast.makeText(this, "Veuillez entrer un nom", Toast.LENGTH_SHORT).show()
            return
        }

        if (description.isEmpty()) {
            Toast.makeText(this, "Veuillez entrer une description", Toast.LENGTH_SHORT).show()
            return
        }

        // Créer une nouvelle tâche
        val nouvelleTache = Tache(nom, description, date, statut, categorie)

        // Ajouter la tâche à la liste
        listeTaches.add(nouvelleTache)

        // Afficher un message de confirmation
        Toast.makeText(
            this,
            "Tâche ajoutée! Total: ${listeTaches.size} tâche(s)",
            Toast.LENGTH_SHORT
        ).show()

        // Vider les champs
        viderChamps()
    }

    // Fonction pour afficher la dernière tâche
    // Fonction pour afficher la dernière tâche
    private fun afficherDerniereTache() {
        if (listeTaches.isEmpty()) {
            Toast.makeText(this, " Aucune tâche enregistrée", Toast.LENGTH_SHORT).show()
            return
        }

        // Récupérer la dernière tâche
        val derniereTache = listeTaches.last()

        //  Remplir les champs avec les données de la tâche
        editTextNom.setText(derniereTache.nom)
        editTextDescription.setText(derniereTache.description)
        editTextDate.setText(derniereTache.date)
        editTextCategorie.setText(derniereTache.categorie)

        // Pour le spinner
        val position = (spinnerStatut.adapter as ArrayAdapter<String>)
            .getPosition(derniereTache.statut)

        spinnerStatut.setSelection(position)

        // Afficher message (optionnel)
        Toast.makeText(this, " Dernière tâche chargée !", Toast.LENGTH_SHORT).show()
    }


    // Fonction pour vider tous les champs
    private fun viderChamps() {
        editTextNom.text.clear()
        editTextDescription.text.clear()
        editTextDate.text.clear()
        spinnerStatut.setSelection(0) // Revenir à "Début"
        editTextCategorie.text.clear()
    }
}