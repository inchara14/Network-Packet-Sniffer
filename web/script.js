// Polls the log file and shows only the newest lines (simple tail)
const LOG_PATH = '../packet_log.txt'; // relative to web/index.html
const POLL_INTERVAL = 1000; // ms
const READ_BYTES = 20000; // read last N bytes of file (best-effort)
let lastText = '';
let autoScroll = true;

const logEl = document.getElementById('log');
const filterEl = document.getElementById('filter');
const statusEl = document.getElementById('status');
const clearBtn = document.getElementById('clearBtn');

clearBtn.addEventListener('click', () => { logEl.textContent = ''; lastText = ''; });

async function fetchLog() {
  try {
    // use cache buster
    const res = await fetch(LOG_PATH + '?_=' + Date.now());
    if (!res.ok) {
      statusEl.textContent = 'Error fetching log';
      return;
    }
    const text = await res.text();

    // if file didn't change, do nothing
    if (text === lastText) {
      statusEl.textContent = new Date().toLocaleTimeString();
      return;
    }

    lastText = text;

    // optional filter
    const filter = filterEl.value.trim().toLowerCase();
    let display = text;
    if (filter) {
      display = text.split('\n').filter(line => line.toLowerCase().includes(filter)).join('\n');
    }

    logEl.textContent = display || 'No packets yet';
    statusEl.textContent = `Updated: ${new Date().toLocaleTimeString()}`;

    // keep scrolled to bottom
    if (autoScroll) {
      logEl.scrollTop = logEl.scrollHeight;
    }
  } catch (err) {
    statusEl.textContent = 'Fetch error';
    console.error(err);
  }
}

// start polling
setInterval(fetchLog, POLL_INTERVAL);
fetchLog();
