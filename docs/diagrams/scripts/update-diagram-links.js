/**
 * ---------------------------------------------------------
 * Update Markdown Diagram References
 * ---------------------------------------------------------
 *
 * Purpose:
 * Inserts SVG image above every Source line.
 *
 * Before
 *
 * **Source:** docs/diagrams/01-example.mmd
 *
 * After
 *
 * ![Example](diagrams/generated/01-example.svg)
 *
 * **Source:** docs/diagrams/01-example.mmd
 *
 * ---------------------------------------------------------
 */

const fs = require("fs");
const path = require("path");

// Markdown files to update
// Project root = scripts folder se 3 level upar
const PROJECT_ROOT = path.resolve(__dirname, "../../..");

console.log("Project Root:", PROJECT_ROOT);

const files = [
    path.join(PROJECT_ROOT, "docs", "02-HLD.md"),
    path.join(PROJECT_ROOT, "docs", "04-Architecture.md")
];

let totalInserted = 0;

/**
 * Convert
 * 01-high-level-architecture
 *
 * into
 *
 * High Level Architecture
 */
function generateAltText(fileName) {

    return fileName
        .replace(/^\d+-/, "")
        .replace(/-/g, " ")
        .replace(/\b\w/g, c => c.toUpperCase());

}

for (const file of files) {

    if (!fs.existsSync(file)) {
        console.log(`❌ File not found : ${file}`);
        continue;
    }

    console.log(`\nProcessing ${file}`);

    let content = fs.readFileSync(file, "utf8");

    /**
     * Match:
     *
     * **Source:** `docs/diagrams/01-example.mmd`
     *
     * OR
     *
     * Source: docs/diagrams/01-example.mmd
     */

    const regex =
        /(\*\*Source:\*\*\s*`?docs\/diagrams\/([A-Za-z0-9\-]+)\.mmd`?|Source:\s*docs\/diagrams\/([A-Za-z0-9\-]+)\.mmd)/g;

    let inserted = 0;

    content = content.replace(regex, (match, full, name1, name2) => {

        const fileName = name1 || name2;

        const imageMarkdown =
            `![${generateAltText(fileName)}](diagrams/generated/${fileName}.svg)`;

        // Prevent duplicate image
        if (content.includes(imageMarkdown)) {
            return match;
        }

        inserted++;

        return `${imageMarkdown}\n\n${match}`;

    });

    fs.writeFileSync(file, content);

    console.log(`✅ Inserted ${inserted} image(s)`);

    totalInserted += inserted;

}

console.log("\n=========================================");
console.log("Documentation Update Completed");
console.log("=========================================");
console.log(`Total Images Inserted : ${totalInserted}`);
console.log("=========================================");