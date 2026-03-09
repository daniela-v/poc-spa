import { useSelector } from 'react-redux';
import {
  Table, TableBody, TableCell, TableContainer, TableHead,
  TableRow, Paper, Typography, Chip, CircularProgress, Box, Alert
} from '@mui/material';

const TYPE_COLORS = {
  TYPE_A: 'primary',
  TYPE_B: 'success',
  TYPE_C: 'warning',
};

/**
 * EntryTable — displays the list of entries. Reads directly from Redux store.
 */
export default function EntryTable() {
  const { items, loading, error } = useSelector((s) => s.entries);

  if (loading) {
    return (
      <Box display="flex" justifyContent="center" py={4}>
        <CircularProgress />
      </Box>
    );
  }

  if (error) {
    return <Alert severity="error">{error}</Alert>;
  }

  return (
    <TableContainer component={Paper} elevation={1}>
      <Table>
        <TableHead>
          <TableRow sx={{ bgcolor: 'primary.main' }}>
            <TableCell sx={{ color: 'white', fontWeight: 700 }}>Numeric Value</TableCell>
            <TableCell sx={{ color: 'white', fontWeight: 700 }}>Type</TableCell>
            <TableCell sx={{ color: 'white', fontWeight: 700 }}>Free Text</TableCell>
          </TableRow>
        </TableHead>
        <TableBody>
          {items.length === 0 ? (
            <TableRow>
              <TableCell colSpan={3} align="center">
                <Typography color="text.secondary" py={3}>
                  No entries yet. Add one above!
                </Typography>
              </TableCell>
            </TableRow>
          ) : (
            items.map((entry) => (
              <TableRow key={entry.id} hover>
                <TableCell>{entry.numericValue}</TableCell>
                <TableCell>
                  <Chip
                    label={entry.selectedType}
                    color={TYPE_COLORS[entry.selectedType] || 'default'}
                    size="small"
                    variant="outlined"
                  />
                </TableCell>
                <TableCell>{entry.freeText}</TableCell>
              </TableRow>
            ))
          )}
        </TableBody>
      </Table>
    </TableContainer>
  );
}
