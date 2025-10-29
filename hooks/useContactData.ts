// hooks/useContactData.ts
import { useCallback, useEffect, useRef, useState } from "react";
import {
  createContact as apiCreate,
  deleteContact as apiDelete,
  getAllContacts as apiGetAll,
  getContactDetail as apiGetById,
  toggleContactBlocked as apiToggleBlocked,
  updateContact as apiUpdate,
} from "../apis/contacts";
import { Contact, ContactFormData } from "../types";

let cacheContacts: Contact[] = [];

export const useContactData = () => {
  const [contacts, setContacts] = useState<Contact[]>(cacheContacts);
  const loadingRef = useRef(false);

  const setAndCache = (list: Contact[]) => {
    cacheContacts = list;
    setContacts(list);
  };

  const refresh = useCallback(async () => {
    if (loadingRef.current) return;
    loadingRef.current = true;
    try {
      const list = await apiGetAll();
      setAndCache(list);
    } finally {
      loadingRef.current = false;
    }
  }, []);

  useEffect(() => {
    if (cacheContacts.length === 0) {
      refresh();
    }
  }, [refresh]);

  const addContact = useCallback(async (data: ContactFormData) => {
    const created = await apiCreate(data);
    setAndCache([created, ...cacheContacts]);
    return created;
  }, []);

  const updateContact = useCallback(
    async (id: string, data: ContactFormData) => {
      const updated = await apiUpdate(id, data);
      setAndCache(cacheContacts.map((c) => (c.id === id ? updated : c)));
      return updated;
    },
    []
  );

  const deleteContact = useCallback(async (id: string) => {
    await apiDelete(id);
    setAndCache(cacheContacts.filter((c) => c.id !== id));
  }, []);

  const toggleBlockStatus = useCallback(async (id: string) => {
    const updated = await apiToggleBlocked(id);
    setAndCache(cacheContacts.map((c) => (c.id === id ? updated : c)));
    return updated;
  }, []);

  const getById = useCallback(async (id: string) => {
    return apiGetById(id);
  }, []);

  return {
    contacts,
    refresh,
    addContact,
    updateContact,
    deleteContact,
    toggleBlockStatus,
    getById,
  };
};
