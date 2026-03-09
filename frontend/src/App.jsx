import { useSelector } from 'react-redux';
import LoginForm from './components/LoginForm';
import MainPage from './components/MainPage';
import { CssBaseline } from '@mui/material';

/**
 * Shows LoginForm when unauthenticated, MainPage when authenticated.
 * Simple token-presence check — for a real app, we would need to add token expiry checking.
 */
export default function App() {
  const token = useSelector((s) => s.auth.token);

  return (
    <>
      <CssBaseline />
      {token ? <MainPage /> : <LoginForm />}
    </>
  );
}
