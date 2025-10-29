import { Contact, ContactFormData, ContactTag } from "../types";
import axiosInstance from "../utils/axiosInstance";

// Kiểu phản hồi chung từ API
interface ApiResponse<T> {
  data: T;
  message?: string;
}

function unwrapResponse<T>(res: any): T {
  if (res?.data?.data !== undefined) return res.data.data as T;
  if (res?.data?.result !== undefined) return res.data.result as T;
  if (res?.data !== undefined) return res.data as T;
  return res as T;
}

// --- Mapping giữa enum hiển thị (TV) và code DB ---
function tagCodeToLabel(code: string): ContactTag {
  switch (String(code).toUpperCase()) {
    case "FAMILY":
      return ContactTag.Family;
    case "FRIEND":
      return ContactTag.Friend;
    case "COLLEAGUE":
      return ContactTag.Colleague;
    case "OTHER":
    default:
      return ContactTag.Other;
  }
}

function tagLabelToCode(
  label: ContactTag
): "FAMILY" | "FRIEND" | "COLLEAGUE" | "OTHER" {
  switch (label) {
    case ContactTag.Family:
      return "FAMILY";
    case ContactTag.Friend:
      return "FRIEND";
    case ContactTag.Colleague:
      return "COLLEAGUE";
    case ContactTag.Other:
    default:
      return "OTHER";
  }
}

// Chuẩn hóa contact từ API về đúng kiểu Contact (TV label)
function normalizeApiContact(api: any): Contact {
  return {
    id: String(api.id ?? api.contactId ?? api._id ?? ""),
    name: api.name ?? "",
    phone: api.phone ?? "",
    tag: tagCodeToLabel(api.tag ?? api.tagCode ?? "OTHER"),
    isBlocked: Boolean(
      api.isBlocked ?? api.blocked ?? api.is_blacklisted ?? false
    ),
  };
}

// Lấy tất cả liên hệ
export async function getAllContacts() {
  const response = await axiosInstance.get<ApiResponse<Contact[]>>("contacts");
  const raw = unwrapResponse<any>(response);
  const list = Array.isArray(raw) ? raw : raw?.items || [];
  return (list as any[]).map(normalizeApiContact);
}

// Lấy danh sách đen (đã chặn)
export async function getBlockedContacts() {
  const response = await axiosInstance.get<ApiResponse<Contact[]>>(
    "contacts/blocked"
  );
  const raw = unwrapResponse<any>(response);
  const list = Array.isArray(raw) ? raw : raw?.items || [];
  return (list as any[]).map(normalizeApiContact);
}

// Lấy chi tiết theo id
export async function getContactDetail(id: string) {
  const response = await axiosInstance.get<ApiResponse<Contact>>(
    `contacts/${id}`
  );
  const raw = unwrapResponse<any>(response);
  return normalizeApiContact(raw);
}

// Tạo mới liên hệ
export async function createContact(payload: ContactFormData) {
  const body = {
    name: payload.name,
    phone: payload.phone,
    tag: tagLabelToCode(payload.tag),
  };
  const response = await axiosInstance.post<ApiResponse<Contact>>(
    "contacts",
    body
  );
  const raw = unwrapResponse<any>(response);
  return normalizeApiContact(raw);
}

// Cập nhật liên hệ
export async function updateContact(id: string, payload: ContactFormData) {
  const body = {
    name: payload.name,
    phone: payload.phone,
    tag: tagLabelToCode(payload.tag),
  };
  const response = await axiosInstance.put<ApiResponse<Contact>>(
    `contacts/${id}`,
    body
  );
  const raw = unwrapResponse<any>(response);
  return normalizeApiContact(raw);
}

// Đảo trạng thái chặn
export async function toggleContactBlocked(id: string) {
  const response = await axiosInstance.patch<ApiResponse<Contact>>(
    `contacts/${id}/toggle-block`
  );
  const raw = unwrapResponse<any>(response);
  return normalizeApiContact(raw);
}

// Xóa liên hệ
export async function deleteContact(id: string) {
  const response = await axiosInstance.delete<ApiResponse<{ id: string }>>(
    `contacts/${id}`
  );
  // backend trả 204, unwrap sẽ trả rỗng; ta chỉ trả về id cho tiện
  try {
    return unwrapResponse<{ id: string }>(response);
  } catch {
    return { id };
  }
}
