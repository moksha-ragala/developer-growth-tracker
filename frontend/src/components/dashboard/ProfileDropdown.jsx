import { useState, useEffect, useRef } from "react";

export default function ProfileDropdown({ profile, onLogout }) {

    const [open, setOpen] = useState(false);

    const ref = useRef();

    useEffect(() => {

        function handleClickOutside(e) {

            if (ref.current && !ref.current.contains(e.target)) {

                setOpen(false);
            }
        }

        document.addEventListener("mousedown", handleClickOutside);

        return () => document.removeEventListener("mousedown", handleClickOutside);

    }, []);

    const name = profile?.name || "Developer";
    const email = profile?.email || "";

    const initials = name
        .split(" ")
        .map((part) => part[0])
        .slice(0, 2)
        .join("")
        .toUpperCase();

    return (
        <div
            ref={ref}
            className="profile-dropdown"
        >

            <div
                className="profile-dropdown__avatar"
                onClick={() => setOpen((v) => !v)}
            >
                {initials || "?"}
            </div>

            {open && (

                <div className="profile-dropdown__menu">

                    <div className="profile-dropdown__header">

                        <div className="profile-dropdown__avatar profile-dropdown__avatar--small">
                            {initials || "?"}
                        </div>

                        <div>

                            <p className="profile-dropdown__name">
                                {name}
                            </p>

                            <p className="profile-dropdown__email">
                                {email}
                            </p>

                        </div>

                    </div>

                    <div
                        className="profile-dropdown__logout"
                        onClick={onLogout}
                    >
                        Logout
                    </div>

                </div>
            )}

        </div>
    );
}
