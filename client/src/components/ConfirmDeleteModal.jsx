import "./styles/ConfirmDeleteModal.css";

function ConfirmDeleteModal({ isOpen, onClose, onConfirm }) {
    if (!isOpen) return null;

    return (
        <div className="confirmation-modal">
            <div className="confirmation-box">
                <h3>Are you sure you want to delete this workout?</h3>
                <div className="confirmation-actions">
                    <button className="cancel-btn" onClick={onClose}>
                        Cancel
                    </button>
                    <button className="confirm-btn" onClick={onConfirm}>
                        Yes, Delete
                    </button>
                </div>
            </div>
        </div>
    );
}

export default ConfirmDeleteModal;
