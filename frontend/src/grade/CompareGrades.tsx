import React from "react";
import { BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, Legend, ResponsiveContainer } from 'recharts';
import { EntityModelGrade, EntityModelModule } from "../api/index";

interface CompareGradesProps {
  grades: EntityModelGrade[];
  modules: EntityModelModule[];
}

const CompareGrades: React.FC<CompareGradesProps> = ({ grades, modules }) => {
  // Calculate percentages for each module
  const data = modules.map((module) => {
    const moduleGrades = grades.filter((grade) => grade.module?.code === module.code);
    const total = moduleGrades.length;
    const over70 = (moduleGrades.filter((grade) => grade.score! >= 70).length / total) * 100;
    const between60And69 = (moduleGrades.filter((grade) => grade.score! >= 60 && grade.score! < 70).length / total) * 100;
    const between50And59 = (moduleGrades.filter((grade) => grade.score! >= 50 && grade.score! < 60).length / total) * 100;
    const between40And49 = (moduleGrades.filter((grade) => grade.score! >= 40 && grade.score! < 50).length / total) * 100;
    const below40 = (moduleGrades.filter((grade) => grade.score! < 40).length / total) * 100;

    return {
      module: module.code,
      over70,
      between60And69,
      between50And59,
      between40And49,
      below40,
    };
  });

  return (
    <ResponsiveContainer width="100%" height={400}>
      <BarChart data={data}>
        <CartesianGrid strokeDasharray="3 3" />
        <XAxis dataKey="module" />
        <YAxis />
        <Tooltip />
        <Legend />
        <Bar dataKey="over70" stackId="a" fill="#8884d8" name="Over 70" />
        <Bar dataKey="between60And69" stackId="a" fill="#82ca9d" name="60-69" />
        <Bar dataKey="between50And59" stackId="a" fill="#ffc658" name="50-59" />
        <Bar dataKey="between40And49" stackId="a" fill="#d0ed57" name="40-49" />
        <Bar dataKey="below40" stackId="a" fill="#ff8042" name="Below 40" />
      </BarChart>
    </ResponsiveContainer>
  );
};

export default CompareGrades;