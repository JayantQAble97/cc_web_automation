
import * as fs from 'fs';
import * as path from 'path';
import * as YAML from 'yaml';

type EnvConfig = { baseUrl: string };

type ProjectConfig = {
  testDir: string;
  [environment: string]: any; // QA/UAT/PROD -> EnvConfig, testDir -> string
};

type ProjectsConfig = {
  projects: Record<string, ProjectConfig>;
};

// Each client keeps its own project config file/folder, so BOB and IDFC URLs
// can be edited independently without touching a shared yaml. Add a new
// client by adding its folder here and creating cc.config.<client>.yaml.
const CLIENT_CONFIG_PATH: Record<string, string> = {
  BOB: '../config/bob/cc.config.bob.yaml',
  IDFC: '../config/idfc/cc.config.idfc.yaml',
};

function loadProjectsConfig(client: string): ProjectsConfig {
  const relativePath = CLIENT_CONFIG_PATH[client];
  if (!relativePath) {
    throw new Error(
      `Unknown CLIENT "${client}" — add it to CLIENT_CONFIG_PATH in utils/projectsConfig.ts and create its config file.`
    );
  }
  const configPath = path.resolve(__dirname, relativePath);
  return YAML.parse(fs.readFileSync(configPath, 'utf8'));
}

export function getProjectConfig(product: string, client: string): ProjectConfig {
  const projectsConfig = loadProjectsConfig(client);
  const projectConfig = projectsConfig.projects[product];
  if (!projectConfig) {
    throw new Error(
      `Unknown PRODUCT "${product}" for CLIENT "${client}" — add it under "projects" in ${CLIENT_CONFIG_PATH[client]}.`
    );
  }
  return projectConfig;
}

export function getBaseUrl(product: string, client: string, environment: string): string {
  const projectConfig = getProjectConfig(product, client);
  const envConfig: EnvConfig | undefined = projectConfig[environment] || projectConfig.QA;
  if (!envConfig) {
    throw new Error(
      `No config for environment "${environment}" (or QA fallback) under projects.${product} in ${CLIENT_CONFIG_PATH[client]}.`
    );
  }
  return envConfig.baseUrl;
}
