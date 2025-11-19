package com.example.timetablebuilder;

import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.widget.*;
import com.google.firebase.database.DatabaseReference;
import java.util.Calendar;

public class AddClassDialog extends Dialog {

    private boolean isEditMode = false;
    private String editDay = null, editKey = null;

    public AddClassDialog(Context context, DatabaseReference ref, String day, String key, ClassModel existingClass) {
        super(context);
        setContentView(R.layout.activity_add_class_dialog);

        Spinner daySpinner = findViewById(R.id.daySpinner);
        EditText subjectInput = findViewById(R.id.subjectInput);
        EditText startTimeInput = findViewById(R.id.startTimeInput);
        EditText endTimeInput = findViewById(R.id.endTimeInput);
        EditText teacherInput = findViewById(R.id.teacherInput);
        EditText roomInput = findViewById(R.id.roomInput);
        Button addBtn = findViewById(R.id.addClassBtn);
        Button cancelBtn = findViewById(R.id.cancelBtn);
        TextView dialogTitle = findViewById(R.id.dialogTitle);

        // Disable keyboard for time fields (clock only)
        startTimeInput.setFocusable(false);
        startTimeInput.setClickable(true);

        endTimeInput.setFocusable(false);
        endTimeInput.setClickable(true);

        // Time picker on click
        startTimeInput.setOnClickListener(v -> showTimePicker(startTimeInput));
        endTimeInput.setOnClickListener(v -> showTimePicker(endTimeInput));

        // Day spinner setup
        ArrayAdapter<String> adapter = new ArrayAdapter<>(context,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"});
        daySpinner.setAdapter(adapter);

        // Editing mode setup
        if (existingClass != null) {
            isEditMode = true;
            editDay = day;
            editKey = key;

            dialogTitle.setText("Edit Class");
            addBtn.setText("Update");

            subjectInput.setText(existingClass.getSubject());
            startTimeInput.setText(existingClass.getStartTime());
            endTimeInput.setText(existingClass.getEndTime());
            teacherInput.setText(existingClass.getTeacher());
            roomInput.setText(existingClass.getRoom());

            int index = adapter.getPosition(existingClass.getDay());
            if (index >= 0) daySpinner.setSelection(index);
        } else {
            dialogTitle.setText("Add New Class");
            addBtn.setText("Add");
        }

        // Add / Update class
        addBtn.setOnClickListener(v -> {
            String selectedDay = daySpinner.getSelectedItem().toString();
            String subject = subjectInput.getText().toString().trim();
            String start = startTimeInput.getText().toString().trim();
            String end = endTimeInput.getText().toString().trim();
            String teacher = teacherInput.getText().toString().trim();
            String room = roomInput.getText().toString().trim();

            if (subject.isEmpty() || start.isEmpty() || end.isEmpty()) {
                Toast.makeText(context, "Please fill required fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (isEditMode) {
                ClassModel updated = new ClassModel(subject, start, end, teacher, room, selectedDay);

                ref.child(editDay).child(editKey).removeValue();
                ref.child(selectedDay).push().setValue(updated)
                        .addOnSuccessListener(aVoid -> {
                            Toast.makeText(context, "Class updated successfully", Toast.LENGTH_SHORT).show();
                            dismiss();
                        })
                        .addOnFailureListener(e ->
                                Toast.makeText(context, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            } else {
                String key1 = ref.child(selectedDay).push().getKey();
                ClassModel model = new ClassModel(subject, start, end, teacher, room, selectedDay);

                ref.child(selectedDay).child(key1).setValue(model)
                        .addOnSuccessListener(aVoid -> {
                            Toast.makeText(context, "Class added successfully", Toast.LENGTH_SHORT).show();
                            dismiss();
                        })
                        .addOnFailureListener(e ->
                                Toast.makeText(context, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        });

        cancelBtn.setOnClickListener(v -> dismiss());
    }

    // ---------------------------------------
    // 🔵 TIME PICKER FUNCTION (AM/PM Format)
    // ---------------------------------------
    private void showTimePicker(EditText targetInput) {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        TimePickerDialog dialog = new TimePickerDialog(getContext(),
                (view, hourOfDay, minuteSelected) -> {

                    String amPm;
                    int formattedHour;

                    if (hourOfDay >= 12) {
                        amPm = "PM";
                        formattedHour = hourOfDay == 12 ? 12 : hourOfDay - 12;
                    } else {
                        amPm = "AM";
                        formattedHour = hourOfDay == 0 ? 12 : hourOfDay;
                    }

                    String time = String.format("%02d:%02d %s", formattedHour, minuteSelected, amPm);
                    targetInput.setText(time);

                }, hour, minute, false);

        dialog.show();
    }
}
