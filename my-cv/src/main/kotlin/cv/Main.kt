package cv

import cv.content.anatoliiCv
import cv.generation.CvApplication

/**
 * Generates CV artifacts from the Kotlin DSL definition.
 *
 * Usage: `Main [root] [target] [buildDirectory]`
 *  - `root` — directory that contains the default build directory (default: `.`)
 *  - `target` — what to generate:
 *      - `latex` — `latex/`: complete LaTeX source directory (generated
 *        sections, bundled document class and fonts, profile photo)
 *      - `web` — `web/`: generated static portfolio files
 *      - `markdown` — `markdown/`: the CV as a single Markdown document
 *      - `all` (default) — all of them
 *  - `buildDirectory` — where these directories are created (default: `build`
 *    in `root`); the `generate…` tasks pass `my-cv/build`
 *
 * Normally invoked through the Gradle tasks `generateLatex` / `generateWeb` / `run`.
 */
fun main(args: Array<String>) = CvApplication(anatoliiCv).run(args)
