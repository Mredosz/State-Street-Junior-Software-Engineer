const BASE_URL = import.meta.env.VITE_BACKEND_BASE_URL;

type HttpMethod = "GET" | "POST" | "PUT" | "PATCH" | "DELETE";

export async function apiRequest<T>(
  method: HttpMethod,
  endpoint: string,
  body?: unknown,
): Promise<T> {
  const response = await fetch(`${BASE_URL}${endpoint}`, {
    method,
    headers: {
      "Content-Type": "application/json",
    },
    ...(body !== undefined && {
      body: JSON.stringify(body),
    }),
  });

  if (!response.ok) {
    const error = await response.json().catch(() => null);
    throw new Error(error?.message || `HTTP Error: ${response.status}`);
  }

  if (response.status === 204 || method === "POST") {
    return undefined as T;
  }

  return response.json();
}
