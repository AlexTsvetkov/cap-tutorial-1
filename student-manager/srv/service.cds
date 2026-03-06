using { tutorial } from '../db/schema';

service StudentService {
    entity Students as projection on tutorial.Students;
}