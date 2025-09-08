import React from "react";
import "./styles/Modal.css";

function Modal({ isOpen, onClose, title, fields, formData, onChange, onSubmit }) {
    if (!isOpen) return null;

    return (
        <div className="modal-overlay" onClick={onClose}>
            <div className="modal-content" onClick={(e) => e.stopPropagation()}>
                <div className="modal-header">
                    <h2>{title}</h2>
                    <button className="modal-close" onClick={onClose}>
                        &times;
                    </button>
                </div>

                <form onSubmit={onSubmit}>
                    <div className="modal-body">
                        {fields.map((field, i) => (
                            <input
                                key={i}
                                type={field.type || "text"}
                                placeholder={field.placeholder}
                                value={formData[field.key]}
                                onChange={(e) => onChange(field.key, e.target.value)}
                                required={field.required || false}
                            />
                        ))}
                    </div>

                    <div className="modal-actions">
                        <button type="button" className="cancel-btn" onClick={onClose}>
                            Cancel
                        </button>
                        <button type="submit" className="submit-btn">
                            Submit
                        </button>
                    </div>
                </form>
            </div>
        </div>
    );
}

export default Modal;