package com.okru.app.features

import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.okru.app.adapter.PomAdapter
import com.okru.app.databinding.FragmentCopomBinding
import com.okru.app.databinding.ItemPomCardBinding
import com.okru.app.model.Pom
import com.okru.app.model.User
import java.text.SimpleDateFormat
import java.util.*

class CoPomFragment : Fragment() {

    private val TAG = "CoPomFragment"
    private val POMODORO_DURATION_MS = 25 * 60 * 1000L

    private var _binding: FragmentCopomBinding? = null
    private val binding get() = _binding!!

    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase

    private var pomodoroTimer: CountDownTimer? = null
    private var timeRemainingMs = POMODORO_DURATION_MS
    private var myPomStatus = "finished"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCopomBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        setupMyPomCard()
        // TODO: Setup RecyclerView and fetch data for followed users
    }

    private fun setupMyPomCard() {
        val myPomCardBinding = ItemPomCardBinding.bind(binding.myPomCard.root)
        myPomCardBinding.pomControls.visibility = View.VISIBLE
        myPomCardBinding.pomUsername.text = auth.currentUser?.displayName ?: "Me"
        myPomCardBinding.pomPlayPauseButton.setOnClickListener {
            if (myPomStatus == "inprogress") {
                pauseTimer()
            } else {
                startTimer()
            }
        }
        updateTimerUI()
    }

    private fun startTimer() {
        myPomStatus = "inprogress"
        binding.myPomCard.root.findViewById<View>(R.id.pom_play_pause_button).let {
            (it as com.google.android.material.button.MaterialButton).text = "Pause"
        }

        pomodoroTimer = object : CountDownTimer(timeRemainingMs, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeRemainingMs = millisUntilFinished
                updateTimerUI()
            }

            override fun onFinish() {
                myPomStatus = "finished"
                timeRemainingMs = POMODORO_DURATION_MS
                updateTimerUI()
                // TODO: Update pom count in Firebase
            }
        }.start()
        updatePomInFirebase()
    }

    private fun pauseTimer() {
        pomodoroTimer?.cancel()
        myPomStatus = "pause"
        binding.myPomCard.root.findViewById<View>(R.id.pom_play_pause_button).let {
            (it as com.google.android.material.button.MaterialButton).text = "Start"
        }
        updatePomInFirebase()
    }

    private fun updateTimerUI() {
        val minutes = (timeRemainingMs / 1000) / 60
        val seconds = (timeRemainingMs / 1000) % 60
        val timeString = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds)

        val pomCardBinding = ItemPomCardBinding.bind(binding.myPomCard.root)
        pomCardBinding.pomTimeRemaining.text = timeString
        val progress = ((POMODORO_DURATION_MS - timeRemainingMs) * 100 / POMODORO_DURATION_MS).toInt()
        pomCardBinding.pomProgressIndicator.progress = progress
    }

    private fun updatePomInFirebase() {
        val userId = auth.currentUser?.uid ?: return
        val date = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(Date())
        val pomRef = database.getReference("prod/poms/$date/$userId").push()

        val pom = Pom(
            elapsed = POMODORO_DURATION_MS - timeRemainingMs,
            modifiedUTC = System.currentTimeMillis(),
            startUTC = System.currentTimeMillis() - (POMODORO_DURATION_MS - timeRemainingMs),
            status = myPomStatus,
            text = ItemPomCardBinding.bind(binding.myPomCard.root).pomTask.text.toString()
        )
        pomRef.setValue(pom)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        pomodoroTimer?.cancel()
        _binding = null
    }
}
