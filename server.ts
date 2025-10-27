import { serve } from "https://deno.land/std/http/server.ts";
import { join } from "https://deno.land/std/path/mod.ts";

const PORT = 8000; // frontend runs here

// Serve static files (HTML, CSS, JS)
const staticFileHandler = async (request: Request) => {
  const url = new URL(request.url);
  let filePath = url.pathname === "/" ? "/login.html" : url.pathname;

  try {
    const file = await Deno.readFile(join(Deno.cwd(), filePath));
    const contentType = filePath.endsWith(".html")
      ? "text/html"
      : filePath.endsWith(".css")
      ? "text/css"
      : "application/javascript";

    return new Response(file, {
      status: 200,
      headers: {
        "Content-Type": contentType,
      },
    });
  } catch {
    return new Response("Not Found", { status: 404 });
  }
};

serve(staticFileHandler, { port: PORT });
console.log(`✅ Frontend running at http://localhost:${PORT}`);
