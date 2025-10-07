import React from 'react';
import CardDataStats from '../../components/CardDataStats';

import TableOne from '../../components/Tables/TableOne';
import DefaultLayout from '../../layout/DefaultLayout';
import axios from 'axios';
import { useState } from 'react';
import { useEffect } from 'react';

const ECommerce: React.FC = () => {
  const [userlist, setUserlist] = useState<any[]>([]);

  useEffect(() => {
    // Définir la requête GET Axios à l'intérieur du hook useEffect
    axios
      .get('http://localhost:8080/auth/allUsers')
      .then((response) => {
        console.log(response);
        console.log(`${response.status} ------- ${response.data.statusCode}`);

        if (response.data.statusCode === 'OK') {
          console.log('ggg');
          // Traiter la réponse réussie
          const userList = response.data.body; // Tableau d'objets Utilisateur
          console.log(userList);
          // Mettre à jour l'état avec les données récupérées
          setUserlist(userList);
        } else {
          // Gérer l'erreur
          console.error('Erreur de la requête GET :', response.data.body);
          throw new Error(response.data.body);
        }
      })
      .catch((error) => {
        // Afficher le message d'erreur ou effectuer d'autres actions selon les besoins
        console.error('Erreur de la requête GET :', error);
        alert(`${error.message} mok`); // Exemple : Afficher un message d'erreur dans une alerte
      });
  }, []);

  const admins = userlist.filter((user) => user.role === 'ROLE_ADMIN');
  const employes = userlist.filter((user) => user.role === 'ROLE_EMPLOYE');

  console.log('Admins:', admins);
  console.log('Employes:', employes);

  return (
    <DefaultLayout>
      <div className="grid grid-cols-1 gap-4 md:grid-cols-2 md:gap-6 xl:grid-cols-4 2xl:gap-7.5">
        <CardDataStats title="Total Users" total={userlist.length.toString()}>
          <svg
            className="fill-primary dark:fill-white"
            width="22"
            height="18"
            viewBox="0 0 22 18"
            fill="none"
            xmlns="http://www.w3.org/2000/svg"
          >
            {/* SVG paths here */}
          </svg>
        </CardDataStats>
        <CardDataStats title="Total Employés" total={employes.length.toString()}>
          <svg
            className="fill-primary dark:fill-white"
            width="22"
            height="18"
            viewBox="0 0 22 18"
            fill="none"
            xmlns="http://www.w3.org/2000/svg"
          >
           
          </svg>
        </CardDataStats>
        <CardDataStats title="Total Admins" total={admins.length.toString()}>
          <svg
            className="fill-primary dark:fill-white"
            width="22"
            height="18"
            viewBox="0 0 22 18"
            fill="none"
            xmlns="http://www.w3.org/2000/svg"
          >
            
          </svg>
        </CardDataStats>
      </div>

      <div className="col-span-12 xl:col-span-8">  
      </div>
        
        <div className="col-span-12 xl:col-span-8">
        <TableOne userlist={admins}  title="Admins" />
        <TableOne userlist={employes}  title="Enseignants"/>
        </div>
      
    </DefaultLayout>

    
  );
};

export default ECommerce;