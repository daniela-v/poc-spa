import { useState } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import { addEntry, clearError } from '../store/slices/entriesSlice';
import {
  Box, Button, TextField, MenuItem, Typography, Alert, CircularProgress, Paper
} from '@mui/material';
import AddIcon from '@mui/icons-material/Add';

/**
 * Frontend doesn't hardcode domain values, the source of truth is the BE — we fetches them from the API (/entries/types).
 */
export default function EntryForm() {
  const dispatch = useDispatch();
  const { types, submitting, error } = useSelector((s) => s.entries);

  const [numericValue, setNumericValue] = useState('');
  const [selectedType, setSelectedType] = useState('');
  const [freeText, setFreeText] = useState('');

  function handleSubmit(e) {
    e.preventDefault();
    dispatch(clearError());
    dispatch(addEntry({
      numericValue: Number(numericValue),
      selectedType,
      freeText,
    })).then((result) => {
      if (!result.error) {
        setNumericValue('');
        setSelectedType('');
        setFreeText('');
      }
    });
  }

  return (
    <Paper elevation={1} sx={{ p: 3, mb: 3 }}>
      <Typography variant="h6" fontWeight={600} mb={2}>Add New Entry</Typography>

      {error && (
        <Alert severity="error" sx={{ mb: 2 }} onClose={() => dispatch(clearError())}>
          {error}
        </Alert>
      )}

      <Box
        component="form"
        onSubmit={handleSubmit}
        display="flex"
        gap={2}
        flexWrap="wrap"
        alignItems="flex-end"
      >
        <TextField
          label="Numeric Value"
          type="number"
          value={numericValue}
          onChange={(e) => setNumericValue(e.target.value)}
          required
          sx={{ minWidth: 160 }}
          inputProps={{ step: 'any' }}
        />

        <TextField
          label="Type"
          select
          value={selectedType}
          onChange={(e) => setSelectedType(e.target.value)}
          required
          sx={{ minWidth: 180 }}
        >
          {types.map((t) => (
            <MenuItem key={t.value} value={t.value}>
              {t.value}
            </MenuItem>
          ))}
        </TextField>

        <TextField
          label="Free Text"
          value={freeText}
          onChange={(e) => setFreeText(e.target.value)}
          required
          sx={{ minWidth: 240, flexGrow: 1 }}
          inputProps={{ maxLength: 255 }}
        />

        <Button
          type="submit"
          variant="contained"
          disabled={submitting}
          startIcon={submitting ? <CircularProgress size={16} color="inherit" /> : <AddIcon />}
          sx={{ height: 56 }}
        >
          Add Entry
        </Button>
      </Box>
    </Paper>
  );
}
