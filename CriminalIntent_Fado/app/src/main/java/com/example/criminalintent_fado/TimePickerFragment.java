package com.example.criminalintent_fado;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TimePicker;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import java.util.Date;
import java.util.Calendar;

public class TimePickerFragment extends DialogFragment {
    public static final String EXTRA_TIME = "com.example.criminalintent.time";
    private static final String ARG_TIME = "time";

    private TimePicker mTimePicker;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        Date time = (Date) getArguments().getSerializable(ARG_TIME);

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(time);

        View v = inflater.inflate(R.layout.dialog_time, container, false);

        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        mTimePicker = (TimePicker) v.findViewById(R.id.dialog_time_picker_widget);
        mTimePicker.setIs24HourView(true);


        mTimePicker.setHour(hour);
        mTimePicker.setMinute(minute);

        Button okButton = v.findViewById(R.id.button_ok);
        Calendar finalCalendar = calendar;
        okButton.setOnClickListener(view -> {
            int year = finalCalendar.get(Calendar.YEAR);
            int month = finalCalendar.get(Calendar.MONTH);
            int day = finalCalendar.get(Calendar.DAY_OF_MONTH);

            int h;
            int m;

            h = mTimePicker.getHour();
            m = mTimePicker.getMinute();

            Log.i("TimePickerFragment",
                    "The values are as follows: year-" + year + " month-" + month + " day-" + day + " hour-" + h + " minutes-" + m);

            Calendar c = Calendar.getInstance();
            c.set(Calendar.YEAR, year);
            c.set(Calendar.MONTH, month);
            c.set(Calendar.DAY_OF_MONTH, day);
            c.set(Calendar.HOUR_OF_DAY, h);
            c.set(Calendar.MINUTE, m);
            c.set(Calendar.SECOND, 0);
            c.set(Calendar.MILLISECOND, 0);

            Date resultTime = c.getTime();
            sendResult(Activity.RESULT_OK, resultTime);
        });

        return v;
    }

    public static TimePickerFragment newInstance(Date time) {
        Bundle args = new Bundle();
        args.putSerializable(ARG_TIME, time);

        TimePickerFragment fragment = new TimePickerFragment();
        fragment.setArguments(args);
        return fragment;
    }

    private void sendResult(int resultCode, Date time) {
        if (getTargetFragment() != null) {
            Intent intent = new Intent();
            intent.putExtra(EXTRA_TIME, time);
            getTargetFragment()
                    .onActivityResult(getTargetRequestCode(), resultCode, intent);
            dismiss();
            return;
        }

        if (getActivity() != null) {
            Intent intent = new Intent();
            intent.putExtra(EXTRA_TIME, time);
            getActivity().setResult(resultCode, intent);
            getActivity().finish();
        }
    }
}
