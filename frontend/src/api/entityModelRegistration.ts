/**
 * written manually
 */

import type { Links } from './links';

export interface EntityModelRegistration {
    _links?: Links;
    id?: string;
    studentId?: string;
    moduleId?: string;
    registrationDate?: string;
}
