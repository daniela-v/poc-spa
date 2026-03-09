import { useEffect } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import { loadEntries, loadEntryTypes } from '../store/slices/entriesSlice';
import { logout } from '../store/slices/authSlice';
import EntryForm from './EntryForm';
import EntryTable from './EntryTable';
import {
  AppBar, Toolbar, Typography, Button, Container, Box
} from '@mui/material';
import LogoutIcon from '@mui/icons-material/Logout';
import TableChartIcon from '@mui/icons-material/TableChart';

/**
 * MainPage — the single page of the SPA
 */
export default function MainPage() {
  const dispatch = useDispatch();
  const token = useSelector((s) => s.auth.token);

  useEffect(() => {
    if (token) {
      dispatch(loadEntries());
      dispatch(loadEntryTypes());
    }
  }, [token, dispatch]);

  return (
    <Box minHeight="100vh" bgcolor="#f5f5f5">
      <AppBar position="static" elevation={1}>
        <Toolbar>
          <TableChartIcon sx={{ mr: 1 }} />
          <Typography variant="h6" fontWeight={700} sx={{ flexGrow: 1 }}>
            SPA POC
          </Typography>
          <Button
            color="inherit"
            startIcon={<LogoutIcon />}
            onClick={() => dispatch(logout())}
          >
            Sign Out
          </Button>
        </Toolbar>
      </AppBar>

      <Container maxWidth="lg" sx={{ py: 4 }}>
        <Typography variant="h5" fontWeight={600} mb={3}>
          Entry Manager
        </Typography>

        <EntryForm />
        <EntryTable />
      </Container>
    </Box>
  );
}
