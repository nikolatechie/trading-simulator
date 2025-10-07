import { BASE_API_URL } from "../data/constants.js";

// updated path to match backend change
const ADMIN_RETRIEVE_PATH = "/api/admin/stocks/retrieve-manual";

/**
 * Trigger backend stock retrieval.
 * Throws on non-2xx responses. Returns backend response text on success.
 *
 * Usage:
 *   import { triggerStockRetrieval } from '../api/admin';
 *   try {
 *     const resp = await triggerStockRetrieval();
 *     console.log('Started:', resp);
 *   } catch (err) {
 *     console.error(err);
 *   }
 */
export async function triggerStockRetrieval() {
  const token = localStorage.getItem("jwt");

  const res = await fetch(`${BASE_API_URL}${ADMIN_RETRIEVE_PATH}`, {
    method: "POST",
    headers: {
      Accept: "text/plain",
      "Content-Type": "application/json",
      ...(token ? { Authorization: `Bearer ${token}` } : {}),
    },
  });

  if (!res.ok) {
    const body = await res.text().catch(() => "");
    throw new Error(`Failed to trigger stock retrieval: ${res.status} ${res.statusText}${body ? ` - ${body}` : ""}`);
  }

  return await res.text();
}