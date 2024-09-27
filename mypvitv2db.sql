--
-- PostgreSQL database dump
--

-- Dumped from database version 16.2
-- Dumped by pg_dump version 16.2

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: api_merchant_account; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.api_merchant_account (
    id bigint NOT NULL,
    api_id bigint NOT NULL,
    merchant_account_id bigint NOT NULL,
    code_url character varying(30) NOT NULL,
    environment character varying(20) NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.api_merchant_account OWNER TO bakoai_user;

--
-- Name: api_merchant_account_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.api_merchant_account_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.api_merchant_account_id_seq OWNER TO bakoai_user;

--
-- Name: api_merchant_account_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.api_merchant_account_id_seq OWNED BY public.api_merchant_account.id;


--
-- Name: apis; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.apis (
    id bigint NOT NULL,
    name character varying(255) NOT NULL,
    description text,
    active boolean DEFAULT true NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone,
    path character varying(50) NOT NULL,
    "order" integer
);


ALTER TABLE public.apis OWNER TO bakoai_user;

--
-- Name: apis_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.apis_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.apis_id_seq OWNER TO bakoai_user;

--
-- Name: apis_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.apis_id_seq OWNED BY public.apis.id;


--
-- Name: cache; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.cache (
    key character varying(255) NOT NULL,
    value text NOT NULL,
    expiration integer NOT NULL
);


ALTER TABLE public.cache OWNER TO bakoai_user;

--
-- Name: cache_locks; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.cache_locks (
    key character varying(255) NOT NULL,
    owner character varying(255) NOT NULL,
    expiration integer NOT NULL
);


ALTER TABLE public.cache_locks OWNER TO bakoai_user;

--
-- Name: callback; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.callback (
    id bigint NOT NULL,
    airtel_money_id character varying(255),
    code character varying(255),
    message character varying(255),
    reference_id character varying(255),
    status_code character varying(255)
);


ALTER TABLE public.callback OWNER TO postgres;

--
-- Name: cities; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.cities (
    id bigint NOT NULL,
    uuid uuid NOT NULL,
    name character varying(100) NOT NULL,
    country_id bigint NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.cities OWNER TO bakoai_user;

--
-- Name: cities_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.cities_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.cities_id_seq OWNER TO bakoai_user;

--
-- Name: cities_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.cities_id_seq OWNED BY public.cities.id;


--
-- Name: countries; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.countries (
    id bigint NOT NULL,
    uuid uuid NOT NULL,
    name character varying(255) NOT NULL,
    iso_code character varying(3) NOT NULL,
    active boolean DEFAULT true NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.countries OWNER TO bakoai_user;

--
-- Name: countries_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.countries_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.countries_id_seq OWNER TO bakoai_user;

--
-- Name: countries_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.countries_id_seq OWNED BY public.countries.id;


--
-- Name: failed_jobs; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.failed_jobs (
    id bigint NOT NULL,
    uuid character varying(255) NOT NULL,
    connection text NOT NULL,
    queue text NOT NULL,
    payload text NOT NULL,
    exception text NOT NULL,
    failed_at timestamp(0) without time zone DEFAULT CURRENT_TIMESTAMP NOT NULL
);


ALTER TABLE public.failed_jobs OWNER TO bakoai_user;

--
-- Name: failed_jobs_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.failed_jobs_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.failed_jobs_id_seq OWNER TO bakoai_user;

--
-- Name: failed_jobs_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.failed_jobs_id_seq OWNED BY public.failed_jobs.id;


--
-- Name: fee_schedules; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.fee_schedules (
    id bigint NOT NULL,
    min double precision,
    max double precision,
    fixed_part double precision,
    variable_part double precision,
    variable_part_cap double precision,
    active boolean DEFAULT true NOT NULL,
    operator_id bigint,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone,
    repatriation_account_type_id bigint,
    operation_account_id bigint,
    type_transaction_id bigint,
    operator_code character varying(255) NOT NULL,
    type_transaction_code character varying(255) NOT NULL,
    repatriation_account_id bigint
);


ALTER TABLE public.fee_schedules OWNER TO bakoai_user;

--
-- Name: fee_schedules_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.fee_schedules_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.fee_schedules_id_seq OWNER TO bakoai_user;

--
-- Name: fee_schedules_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.fee_schedules_id_seq OWNED BY public.fee_schedules.id;


--
-- Name: industry_sectors; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.industry_sectors (
    id bigint NOT NULL,
    uuid uuid NOT NULL,
    name character varying(255) NOT NULL,
    description text,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.industry_sectors OWNER TO bakoai_user;

--
-- Name: industry_sectors_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.industry_sectors_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.industry_sectors_id_seq OWNER TO bakoai_user;

--
-- Name: industry_sectors_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.industry_sectors_id_seq OWNED BY public.industry_sectors.id;


--
-- Name: ip_addresses; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.ip_addresses (
    id bigint NOT NULL,
    uuid uuid NOT NULL,
    ip inet NOT NULL,
    active boolean DEFAULT true NOT NULL,
    operator_id bigint,
    merchant_account_id bigint,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone,
    operator_code character varying(30)
);


ALTER TABLE public.ip_addresses OWNER TO bakoai_user;

--
-- Name: ip_addresses_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.ip_addresses_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.ip_addresses_id_seq OWNER TO bakoai_user;

--
-- Name: ip_addresses_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.ip_addresses_id_seq OWNED BY public.ip_addresses.id;


--
-- Name: job_batches; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.job_batches (
    id character varying(255) NOT NULL,
    name character varying(255) NOT NULL,
    total_jobs integer NOT NULL,
    pending_jobs integer NOT NULL,
    failed_jobs integer NOT NULL,
    failed_job_ids text NOT NULL,
    options text,
    cancelled_at integer,
    created_at integer NOT NULL,
    finished_at integer
);


ALTER TABLE public.job_batches OWNER TO bakoai_user;

--
-- Name: jobs; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.jobs (
    id bigint NOT NULL,
    queue character varying(255) NOT NULL,
    payload text NOT NULL,
    attempts smallint NOT NULL,
    reserved_at integer,
    available_at integer NOT NULL,
    created_at integer NOT NULL
);


ALTER TABLE public.jobs OWNER TO bakoai_user;

--
-- Name: jobs_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.jobs_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.jobs_id_seq OWNER TO bakoai_user;

--
-- Name: jobs_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.jobs_id_seq OWNED BY public.jobs.id;


--
-- Name: media; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.media (
    id bigint NOT NULL,
    model_type character varying(255) NOT NULL,
    model_id bigint NOT NULL,
    uuid uuid,
    collection_name character varying(255) NOT NULL,
    name character varying(255) NOT NULL,
    file_name character varying(255) NOT NULL,
    mime_type character varying(255),
    disk character varying(255) NOT NULL,
    conversions_disk character varying(255),
    size bigint NOT NULL,
    manipulations json NOT NULL,
    custom_properties json NOT NULL,
    generated_conversions json NOT NULL,
    responsive_images json NOT NULL,
    order_column integer,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.media OWNER TO bakoai_user;

--
-- Name: media_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.media_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.media_id_seq OWNER TO bakoai_user;

--
-- Name: media_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.media_id_seq OWNED BY public.media.id;


--
-- Name: media_types; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.media_types (
    id bigint NOT NULL,
    name character varying(255) NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone,
    uuid uuid NOT NULL
);


ALTER TABLE public.media_types OWNER TO bakoai_user;

--
-- Name: media_types_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.media_types_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.media_types_id_seq OWNER TO bakoai_user;

--
-- Name: media_types_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.media_types_id_seq OWNED BY public.media_types.id;


--
-- Name: merchant_account_service; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.merchant_account_service (
    id bigint NOT NULL,
    url character varying(255) NOT NULL,
    active boolean DEFAULT true NOT NULL,
    service_id bigint NOT NULL,
    merchant_account_id bigint NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.merchant_account_service OWNER TO bakoai_user;

--
-- Name: merchant_account_service_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.merchant_account_service_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.merchant_account_service_id_seq OWNER TO bakoai_user;

--
-- Name: merchant_account_service_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.merchant_account_service_id_seq OWNED BY public.merchant_account_service.id;


--
-- Name: merchant_accounts; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.merchant_accounts (
    id bigint NOT NULL,
    company_name character varying(50),
    company_creation_date date,
    nickname character varying(20),
    email character varying(50),
    phone character varying(15),
    slug character varying(20) NOT NULL,
    website character varying(150),
    active boolean DEFAULT true NOT NULL,
    industry_sector_id bigint,
    city_id bigint,
    owner_id bigint NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone,
    nif character varying(30),
    profile_status character varying(30) DEFAULT 'incomplete'::character varying NOT NULL,
    profile_validated_at timestamp(0) without time zone,
    in_live_mode boolean DEFAULT false NOT NULL
);


ALTER TABLE public.merchant_accounts OWNER TO bakoai_user;

--
-- Name: merchant_accounts_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.merchant_accounts_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.merchant_accounts_id_seq OWNER TO bakoai_user;

--
-- Name: merchant_accounts_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.merchant_accounts_id_seq OWNED BY public.merchant_accounts.id;


--
-- Name: migrations; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.migrations (
    id integer NOT NULL,
    migration character varying(255) NOT NULL,
    batch integer NOT NULL
);


ALTER TABLE public.migrations OWNER TO bakoai_user;

--
-- Name: migrations_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.migrations_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.migrations_id_seq OWNER TO bakoai_user;

--
-- Name: migrations_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.migrations_id_seq OWNED BY public.migrations.id;


--
-- Name: model_has_permissions; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.model_has_permissions (
    permission_id bigint NOT NULL,
    model_type character varying(255) NOT NULL,
    model_id bigint NOT NULL
);


ALTER TABLE public.model_has_permissions OWNER TO bakoai_user;

--
-- Name: model_has_roles; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.model_has_roles (
    role_id bigint NOT NULL,
    model_type character varying(255) NOT NULL,
    model_id bigint NOT NULL
);


ALTER TABLE public.model_has_roles OWNER TO bakoai_user;

--
-- Name: operation_account_test; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.operation_account_test (
    id bigint NOT NULL,
    operation_account_id bigint NOT NULL,
    test_id bigint NOT NULL,
    response_code integer NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.operation_account_test OWNER TO bakoai_user;

--
-- Name: operation_account_test_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.operation_account_test_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.operation_account_test_id_seq OWNER TO bakoai_user;

--
-- Name: operation_account_test_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.operation_account_test_id_seq OWNED BY public.operation_account_test.id;


--
-- Name: operation_account_type_transaction; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.operation_account_type_transaction (
    id bigint NOT NULL,
    active boolean DEFAULT true NOT NULL,
    operation_account_id bigint NOT NULL,
    operator_type_transaction_id bigint NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.operation_account_type_transaction OWNER TO bakoai_user;

--
-- Name: operation_account_type_transaction_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.operation_account_type_transaction_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.operation_account_type_transaction_id_seq OWNER TO bakoai_user;

--
-- Name: operation_account_type_transaction_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.operation_account_type_transaction_id_seq OWNED BY public.operation_account_type_transaction.id;


--
-- Name: operation_accounts; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.operation_accounts (
    id bigint NOT NULL,
    code character varying(255) NOT NULL,
    name character varying(255) NOT NULL,
    balance double precision NOT NULL,
    active boolean DEFAULT true NOT NULL,
    merchant_account_id bigint NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone,
    client_id character varying(255),
    client_secret character varying(255),
    environment character varying(20) NOT NULL,
    secret_key text NOT NULL,
    repatriation_threshold_amount double precision DEFAULT '0'::double precision NOT NULL,
    max_balance double precision DEFAULT '10000000'::double precision NOT NULL,
    repatriation_max_amount_per_day double precision DEFAULT '2000000'::double precision NOT NULL,
    repatriation_max_amount_per_week double precision DEFAULT '5000000'::double precision NOT NULL,
    repatriation_max_amount_per_month double precision DEFAULT '10000000'::double precision NOT NULL,
    has_automatable_repatriation boolean DEFAULT false NOT NULL,
    repatriation_account_id bigint
);


ALTER TABLE public.operation_accounts OWNER TO bakoai_user;

--
-- Name: operation_accounts_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.operation_accounts_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.operation_accounts_id_seq OWNER TO bakoai_user;

--
-- Name: operation_accounts_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.operation_accounts_id_seq OWNED BY public.operation_accounts.id;


--
-- Name: operator_fee_schedules; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.operator_fee_schedules (
    id bigint NOT NULL,
    min double precision,
    max double precision,
    variable_part_cap double precision,
    fixed_part double precision,
    variable_part double precision,
    active boolean,
    operator_id bigint,
    created_at timestamp without time zone,
    updated_at timestamp without time zone,
    operator_code character varying(255),
    type_transaction_code character varying(255)
);


ALTER TABLE public.operator_fee_schedules OWNER TO postgres;

--
-- Name: operator_service; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.operator_service (
    id bigint NOT NULL,
    active boolean DEFAULT true NOT NULL,
    operator_id bigint NOT NULL,
    service_id bigint NOT NULL
);


ALTER TABLE public.operator_service OWNER TO bakoai_user;

--
-- Name: operator_service_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.operator_service_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.operator_service_id_seq OWNER TO bakoai_user;

--
-- Name: operator_service_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.operator_service_id_seq OWNED BY public.operator_service.id;


--
-- Name: operator_type_transaction; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.operator_type_transaction (
    id bigint NOT NULL,
    active boolean DEFAULT true NOT NULL,
    operator_id bigint NOT NULL,
    type_transaction_id bigint NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.operator_type_transaction OWNER TO bakoai_user;

--
-- Name: operator_type_transaction_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.operator_type_transaction_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.operator_type_transaction_id_seq OWNER TO bakoai_user;

--
-- Name: operator_type_transaction_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.operator_type_transaction_id_seq OWNED BY public.operator_type_transaction.id;


--
-- Name: operators; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.operators (
    id bigint NOT NULL,
    uuid uuid NOT NULL,
    name character varying(50) NOT NULL,
    slug character varying(50) NOT NULL,
    description text,
    regex character varying(255) NOT NULL,
    active boolean DEFAULT true NOT NULL,
    country_id bigint NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone,
    image_path character varying(255)
);


ALTER TABLE public.operators OWNER TO bakoai_user;

--
-- Name: operators_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.operators_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.operators_id_seq OWNER TO bakoai_user;

--
-- Name: operators_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.operators_id_seq OWNED BY public.operators.id;


--
-- Name: password_reset_tokens; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.password_reset_tokens (
    email character varying(255) NOT NULL,
    token character varying(255) NOT NULL,
    created_at timestamp(0) without time zone
);


ALTER TABLE public.password_reset_tokens OWNER TO bakoai_user;

--
-- Name: permissions; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.permissions (
    id bigint NOT NULL,
    name character varying(255) NOT NULL,
    guard_name character varying(255) NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.permissions OWNER TO bakoai_user;

--
-- Name: permissions_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.permissions_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.permissions_id_seq OWNER TO bakoai_user;

--
-- Name: permissions_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.permissions_id_seq OWNED BY public.permissions.id;


--
-- Name: personal_access_tokens; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.personal_access_tokens (
    id bigint NOT NULL,
    tokenable_type character varying(255) NOT NULL,
    tokenable_id bigint NOT NULL,
    name character varying(255) NOT NULL,
    token character varying(64) NOT NULL,
    abilities text,
    last_used_at timestamp(0) without time zone,
    expires_at timestamp(0) without time zone,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.personal_access_tokens OWNER TO bakoai_user;

--
-- Name: personal_access_tokens_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.personal_access_tokens_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.personal_access_tokens_id_seq OWNER TO bakoai_user;

--
-- Name: personal_access_tokens_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.personal_access_tokens_id_seq OWNED BY public.personal_access_tokens.id;


--
-- Name: profile_validations; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.profile_validations (
    id bigint NOT NULL,
    reason text,
    status character varying(255) NOT NULL,
    merchant_account_id bigint NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.profile_validations OWNER TO bakoai_user;

--
-- Name: profile_validations_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.profile_validations_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.profile_validations_id_seq OWNER TO bakoai_user;

--
-- Name: profile_validations_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.profile_validations_id_seq OWNED BY public.profile_validations.id;


--
-- Name: repatriation_account_types; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.repatriation_account_types (
    id bigint NOT NULL,
    name character varying(100) NOT NULL,
    description text,
    max_processing_time bigint NOT NULL,
    max_amount_per_transaction double precision,
    max_amount_per_day double precision,
    max_amount_per_week double precision,
    max_amount_per_month double precision,
    active boolean DEFAULT true NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone,
    uuid uuid NOT NULL,
    automatable boolean DEFAULT false NOT NULL,
    account_number_mask character varying(100),
    repatriation_operation_id bigint,
    repatriation_operator_id bigint,
    is_instant boolean
);


ALTER TABLE public.repatriation_account_types OWNER TO bakoai_user;

--
-- Name: repatriation_account_types_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.repatriation_account_types_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.repatriation_account_types_id_seq OWNER TO bakoai_user;

--
-- Name: repatriation_account_types_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.repatriation_account_types_id_seq OWNED BY public.repatriation_account_types.id;


--
-- Name: repatriation_accounts; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.repatriation_accounts (
    id bigint NOT NULL,
    code character varying(20) NOT NULL,
    name character varying(100) NOT NULL,
    active boolean DEFAULT true NOT NULL,
    account_number character varying(30) NOT NULL,
    repatriation_account_type_id bigint NOT NULL,
    merchant_account_id bigint NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone,
    mode character varying(255),
    rapatriation_account_id bigint,
    uuid uuid
);


ALTER TABLE public.repatriation_accounts OWNER TO bakoai_user;

--
-- Name: repatriation_accounts_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.repatriation_accounts_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.repatriation_accounts_id_seq OWNER TO bakoai_user;

--
-- Name: repatriation_accounts_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.repatriation_accounts_id_seq OWNED BY public.repatriation_accounts.id;


--
-- Name: repatriation_fee_schedules; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.repatriation_fee_schedules (
    id bigint NOT NULL,
    min double precision,
    max double precision,
    fixed_part double precision,
    variable_part double precision,
    variable_part_cap double precision,
    active boolean DEFAULT true NOT NULL,
    repatriation_account_type_id bigint,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.repatriation_fee_schedules OWNER TO bakoai_user;

--
-- Name: repatriation_fee_schedules_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.repatriation_fee_schedules_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.repatriation_fee_schedules_id_seq OWNER TO bakoai_user;

--
-- Name: repatriation_fee_schedules_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.repatriation_fee_schedules_id_seq OWNED BY public.repatriation_fee_schedules.id;


--
-- Name: repatriation_operations; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.repatriation_operations (
    id bigint NOT NULL,
    uuid uuid NOT NULL,
    code character varying(50) NOT NULL,
    description text,
    active boolean DEFAULT true NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.repatriation_operations OWNER TO bakoai_user;

--
-- Name: repatriation_operations_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.repatriation_operations_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.repatriation_operations_id_seq OWNER TO bakoai_user;

--
-- Name: repatriation_operations_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.repatriation_operations_id_seq OWNED BY public.repatriation_operations.id;


--
-- Name: repatriation_operators; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.repatriation_operators (
    id bigint NOT NULL,
    uuid uuid NOT NULL,
    name character varying(50) NOT NULL,
    description character varying(255),
    active boolean DEFAULT true NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.repatriation_operators OWNER TO bakoai_user;

--
-- Name: repatriation_operators_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.repatriation_operators_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.repatriation_operators_id_seq OWNER TO bakoai_user;

--
-- Name: repatriation_operators_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.repatriation_operators_id_seq OWNED BY public.repatriation_operators.id;


--
-- Name: repatriation_ref_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.repatriation_ref_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.repatriation_ref_seq OWNER TO postgres;

--
-- Name: repatriation_requests; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.repatriation_requests (
    id bigint NOT NULL,
    reference character varying(30) NOT NULL,
    amount double precision NOT NULL,
    fees double precision NOT NULL,
    repatriation_account_id bigint NOT NULL,
    operation_account_id bigint NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone,
    uuid uuid NOT NULL,
    status character varying(20) DEFAULT 'PENDING'::character varying NOT NULL,
    active boolean
);


ALTER TABLE public.repatriation_requests OWNER TO bakoai_user;

--
-- Name: repatriation_requests_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.repatriation_requests_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.repatriation_requests_id_seq OWNER TO bakoai_user;

--
-- Name: repatriation_requests_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.repatriation_requests_id_seq OWNED BY public.repatriation_requests.id;


--
-- Name: repatriation_transactions; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.repatriation_transactions (
    id bigint NOT NULL,
    evidence character varying(255),
    status character varying(255) NOT NULL,
    transaction_date timestamp(0) without time zone NOT NULL,
    repatriation_request_id bigint,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone,
    done boolean,
    repatriation_mode character varying(255),
    repatriation_request_reference character varying(255),
    repatriation_account_id bigint,
    amount double precision,
    phone_number character varying(50),
    CONSTRAINT repatriation_transactions_repatriation_mode_check CHECK (((repatriation_mode)::text = ANY ((ARRAY['AUTO'::character varying, 'MANUAL'::character varying])::text[])))
);


ALTER TABLE public.repatriation_transactions OWNER TO bakoai_user;

--
-- Name: repatriation_transactions_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.repatriation_transactions_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.repatriation_transactions_id_seq OWNER TO bakoai_user;

--
-- Name: repatriation_transactions_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.repatriation_transactions_id_seq OWNED BY public.repatriation_transactions.id;


--
-- Name: role_has_permissions; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.role_has_permissions (
    permission_id bigint NOT NULL,
    role_id bigint NOT NULL
);


ALTER TABLE public.role_has_permissions OWNER TO bakoai_user;

--
-- Name: roles; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.roles (
    id bigint NOT NULL,
    name character varying(255) NOT NULL,
    guard_name character varying(255) NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.roles OWNER TO bakoai_user;

--
-- Name: roles_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.roles_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.roles_id_seq OWNER TO bakoai_user;

--
-- Name: roles_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.roles_id_seq OWNED BY public.roles.id;


--
-- Name: services; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.services (
    id bigint NOT NULL,
    uuid uuid NOT NULL,
    name character varying(30) NOT NULL,
    description text,
    active boolean DEFAULT true NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.services OWNER TO bakoai_user;

--
-- Name: services_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.services_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.services_id_seq OWNER TO bakoai_user;

--
-- Name: services_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.services_id_seq OWNED BY public.services.id;


--
-- Name: sessions; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.sessions (
    id character varying(255) NOT NULL,
    user_id bigint,
    ip_address character varying(45),
    user_agent text,
    payload text NOT NULL,
    last_activity integer NOT NULL
);


ALTER TABLE public.sessions OWNER TO bakoai_user;

--
-- Name: tbl_transaction_event_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.tbl_transaction_event_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.tbl_transaction_event_seq OWNER TO postgres;

--
-- Name: tests; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.tests (
    id bigint NOT NULL,
    uuid uuid NOT NULL,
    name character varying(255) NOT NULL,
    description text,
    result character varying(255) NOT NULL,
    result_code character varying(255) NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone,
    type_transaction_id bigint NOT NULL,
    occurrences smallint DEFAULT '1'::smallint NOT NULL
);


ALTER TABLE public.tests OWNER TO bakoai_user;

--
-- Name: tests_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.tests_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.tests_id_seq OWNER TO bakoai_user;

--
-- Name: tests_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.tests_id_seq OWNED BY public.tests.id;


--
-- Name: transaction; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.transaction (
    id bigint NOT NULL,
    created_at timestamp without time zone NOT NULL,
    updated_at timestamp without time zone NOT NULL,
    created_by character varying(255) NOT NULL,
    updated_by character varying(255) NOT NULL,
    reference_id character varying(255),
    amount double precision NOT NULL,
    msisdn character varying(255) NOT NULL,
    transaction_id character varying(255) NOT NULL,
    operator_transaction_id character varying(255) NOT NULL,
    currency character varying(255) NOT NULL,
    country character varying(255) NOT NULL,
    agent character varying(255),
    callback_url_code character varying(255),
    failed_redirection_url_code character varying(255),
    redirection_url_code character varying(255),
    fees double precision,
    free_info character varying(255),
    operation_account character varying(255) NOT NULL,
    status character varying(255) NOT NULL,
    type character varying(255),
    operator character varying(255),
    operation character varying(255),
    charge character varying(255) NOT NULL,
    is_deleted boolean,
    service character varying(255),
    account_operation_id bigint,
    callback_content_type character varying(255),
    visa_reference character varying(255),
    callback_url character varying(255),
    url_key character varying(255),
    expires_at timestamp without time zone,
    failed_redirection_url character varying(255),
    is_opened boolean,
    is_used boolean,
    redirection_url character varying(255)
);


ALTER TABLE public.transaction OWNER TO bakoai_user;

--
-- Name: transaction_event; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.transaction_event (
    id bigint NOT NULL,
    created_at timestamp without time zone NOT NULL,
    updated_at timestamp without time zone NOT NULL,
    created_by character varying(255) NOT NULL,
    updated_by character varying(255) NOT NULL,
    reference_id character varying(255),
    amount double precision NOT NULL,
    msisdn character varying(255) NOT NULL,
    transaction_id character varying(255) NOT NULL,
    operator_transaction_id character varying(255) NOT NULL,
    currency character varying(255) NOT NULL,
    country character varying(255) NOT NULL,
    agent character varying(255),
    callback_url_code character varying(255),
    failed_redirection_url_code character varying(255),
    redirection_url_code character varying(255),
    fees double precision,
    free_info character varying(255),
    operation_account character varying(255) NOT NULL,
    status character varying(255) NOT NULL,
    type character varying(255),
    operator character varying(255),
    operation character varying(255),
    charge character varying(255) NOT NULL,
    is_deleted boolean,
    service character varying(255),
    account_operation_id bigint,
    callback_content_type character varying(255),
    visa_reference character varying(255),
    callback_url character varying(255),
    url_key character varying(255),
    expires_at timestamp without time zone,
    failed_redirection_url character varying(255),
    is_opened boolean,
    is_used boolean,
    redirection_url character varying(255)
);


ALTER TABLE public.transaction_event OWNER TO bakoai_user;

--
-- Name: transaction_event_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.transaction_event_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.transaction_event_id_seq OWNER TO bakoai_user;

--
-- Name: transaction_event_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.transaction_event_id_seq OWNED BY public.transaction_event.id;


--
-- Name: transaction_event_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.transaction_event_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.transaction_event_seq OWNER TO postgres;

--
-- Name: transaction_history; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.transaction_history (
    id bigint NOT NULL,
    created_at timestamp without time zone NOT NULL,
    updated_at timestamp without time zone NOT NULL,
    created_by character varying(255) NOT NULL,
    updated_by character varying(255) NOT NULL,
    reference_id character varying(255),
    amount double precision NOT NULL,
    msisdn character varying(255) NOT NULL,
    transaction_id character varying(255) NOT NULL,
    operator_transaction_id character varying(255) NOT NULL,
    currency character varying(255) NOT NULL,
    country character varying(255) NOT NULL,
    agent character varying(255),
    callback_url_code character varying(255),
    failed_redirection_url_code character varying(255),
    redirection_url_code character varying(255),
    fees double precision,
    free_info character varying(255),
    operation_account character varying(255) NOT NULL,
    status character varying(255) NOT NULL,
    type character varying(255),
    operator character varying(255),
    operation character varying(255),
    charge character varying(255) NOT NULL,
    is_deleted boolean,
    service character varying(255),
    account_operation_id bigint,
    callback_content_type character varying(255),
    visa_reference character varying(255),
    callback_url character varying(255),
    url_key character varying(255),
    expires_at timestamp without time zone,
    failed_redirection_url character varying(255),
    is_opened boolean,
    is_used boolean,
    redirection_url character varying(255)
);


ALTER TABLE public.transaction_history OWNER TO bakoai_user;

--
-- Name: transaction_history_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.transaction_history_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.transaction_history_id_seq OWNER TO bakoai_user;

--
-- Name: transaction_history_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.transaction_history_id_seq OWNED BY public.transaction_history.id;


--
-- Name: transaction_history_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.transaction_history_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.transaction_history_seq OWNER TO postgres;

--
-- Name: transaction_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.transaction_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.transaction_id_seq OWNER TO bakoai_user;

--
-- Name: transaction_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.transaction_id_seq OWNED BY public.transaction.id;


--
-- Name: transaction_ref_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.transaction_ref_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.transaction_ref_seq OWNER TO postgres;

--
-- Name: transaction_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.transaction_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.transaction_seq OWNER TO postgres;

--
-- Name: transaction_test; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.transaction_test (
    id bigint NOT NULL,
    created_at timestamp without time zone NOT NULL,
    updated_at timestamp without time zone NOT NULL,
    created_by character varying(255) NOT NULL,
    updated_by character varying(255) NOT NULL,
    amount double precision NOT NULL,
    msisdn character varying(255) NOT NULL,
    transaction_id character varying(255) NOT NULL,
    operator_transaction_id character varying(255) NOT NULL,
    currency character varying(255) NOT NULL,
    country character varying(255) NOT NULL,
    agent character varying(255),
    callback_url_code character varying(255),
    failed_redirection_url_code character varying(255),
    redirection_url_code character varying(255),
    fees double precision,
    free_info character varying(255),
    operation_account character varying(255) NOT NULL,
    status character varying(255) NOT NULL,
    type character varying(255),
    operator character varying(255),
    operation character varying(255),
    charge character varying(255) NOT NULL,
    url_key character varying(255),
    expires_at timestamp without time zone,
    is_deleted boolean,
    is_used boolean,
    service character varying(255),
    account_operation_id bigint,
    callback_content_type character varying(255),
    visa_reference character varying(255),
    callback_url character varying(255),
    response_code integer,
    merchant_response_code integer,
    failed_redirection_url character varying(255),
    is_opened boolean,
    redirection_url character varying(255)
);


ALTER TABLE public.transaction_test OWNER TO bakoai_user;

--
-- Name: transaction_test_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.transaction_test_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.transaction_test_id_seq OWNER TO bakoai_user;

--
-- Name: transaction_test_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.transaction_test_id_seq OWNED BY public.transaction_test.id;


--
-- Name: transaction_test_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.transaction_test_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.transaction_test_seq OWNER TO postgres;

--
-- Name: transaction_url; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.transaction_url (
    id bigint NOT NULL,
    created_at timestamp without time zone NOT NULL,
    updated_at timestamp without time zone NOT NULL,
    created_by character varying(255) NOT NULL,
    updated_by character varying(255) NOT NULL,
    amount double precision NOT NULL,
    msisdn character varying(255),
    transaction_id character varying(255) NOT NULL,
    operator_transaction_id character varying(255) NOT NULL,
    currency character varying(255) NOT NULL,
    country character varying(255) NOT NULL,
    agent character varying(255),
    callback_url_code character varying(255),
    failed_redirection_url_code character varying(255),
    redirection_url_code character varying(255),
    fees double precision,
    free_info character varying(255),
    operation_account character varying(255) NOT NULL,
    status character varying(255) NOT NULL,
    type character varying(255),
    operator character varying(255),
    operation character varying(255),
    charge character varying(255) NOT NULL,
    is_deleted boolean,
    is_used boolean,
    service character varying(255),
    account_operation_id bigint,
    callback_content_type character varying(255),
    visa_reference character varying(255),
    callback_url character varying(255),
    url_key character varying(255),
    expires_at timestamp without time zone,
    failed_redirection_url character varying(255),
    is_opened boolean,
    redirection_url character varying(255)
);


ALTER TABLE public.transaction_url OWNER TO bakoai_user;

--
-- Name: transaction_url_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.transaction_url_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.transaction_url_id_seq OWNER TO bakoai_user;

--
-- Name: transaction_url_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.transaction_url_id_seq OWNED BY public.transaction_url.id;


--
-- Name: transaction_url_ref_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.transaction_url_ref_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.transaction_url_ref_seq OWNER TO postgres;

--
-- Name: transaction_url_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.transaction_url_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.transaction_url_seq OWNER TO postgres;

--
-- Name: type_transactions; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.type_transactions (
    id bigint NOT NULL,
    uuid uuid NOT NULL,
    name character varying(30) NOT NULL,
    active boolean DEFAULT true NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.type_transactions OWNER TO bakoai_user;

--
-- Name: type_transactions_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.type_transactions_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.type_transactions_id_seq OWNER TO bakoai_user;

--
-- Name: type_transactions_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.type_transactions_id_seq OWNED BY public.type_transactions.id;


--
-- Name: urls; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.urls (
    id bigint NOT NULL,
    code character varying(15) NOT NULL,
    type character varying(20) NOT NULL,
    value character varying(255) NOT NULL,
    active boolean DEFAULT true NOT NULL,
    merchant_account_id bigint NOT NULL,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone,
    uuid uuid NOT NULL
);


ALTER TABLE public.urls OWNER TO bakoai_user;

--
-- Name: urls_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.urls_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.urls_id_seq OWNER TO bakoai_user;

--
-- Name: urls_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.urls_id_seq OWNED BY public.urls.id;


--
-- Name: users; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.users (
    id bigint NOT NULL,
    firstname character varying(255) NOT NULL,
    lastname character varying(255) NOT NULL,
    email character varying(255) NOT NULL,
    phone character varying(255) NOT NULL,
    email_verified_at timestamp(0) without time zone,
    password character varying(255),
    active boolean DEFAULT true NOT NULL,
    remember_token character varying(100),
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone,
    uuid uuid NOT NULL,
    parent_id bigint
);


ALTER TABLE public.users OWNER TO bakoai_user;

--
-- Name: users_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.users_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.users_id_seq OWNER TO bakoai_user;

--
-- Name: users_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.users_id_seq OWNED BY public.users.id;


--
-- Name: verification_codes; Type: TABLE; Schema: public; Owner: bakoai_user
--

CREATE TABLE public.verification_codes (
    id bigint NOT NULL,
    uuid uuid NOT NULL,
    code character varying(10) NOT NULL,
    expires_at integer NOT NULL,
    user_id bigint NOT NULL,
    deleted_at timestamp(0) without time zone,
    created_at timestamp(0) without time zone,
    updated_at timestamp(0) without time zone
);


ALTER TABLE public.verification_codes OWNER TO bakoai_user;

--
-- Name: verification_codes_id_seq; Type: SEQUENCE; Schema: public; Owner: bakoai_user
--

CREATE SEQUENCE public.verification_codes_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.verification_codes_id_seq OWNER TO bakoai_user;

--
-- Name: verification_codes_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: bakoai_user
--

ALTER SEQUENCE public.verification_codes_id_seq OWNED BY public.verification_codes.id;


--
-- Name: api_merchant_account id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.api_merchant_account ALTER COLUMN id SET DEFAULT nextval('public.api_merchant_account_id_seq'::regclass);


--
-- Name: apis id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.apis ALTER COLUMN id SET DEFAULT nextval('public.apis_id_seq'::regclass);


--
-- Name: cities id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.cities ALTER COLUMN id SET DEFAULT nextval('public.cities_id_seq'::regclass);


--
-- Name: countries id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.countries ALTER COLUMN id SET DEFAULT nextval('public.countries_id_seq'::regclass);


--
-- Name: failed_jobs id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.failed_jobs ALTER COLUMN id SET DEFAULT nextval('public.failed_jobs_id_seq'::regclass);


--
-- Name: fee_schedules id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.fee_schedules ALTER COLUMN id SET DEFAULT nextval('public.fee_schedules_id_seq'::regclass);


--
-- Name: industry_sectors id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.industry_sectors ALTER COLUMN id SET DEFAULT nextval('public.industry_sectors_id_seq'::regclass);


--
-- Name: ip_addresses id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.ip_addresses ALTER COLUMN id SET DEFAULT nextval('public.ip_addresses_id_seq'::regclass);


--
-- Name: jobs id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.jobs ALTER COLUMN id SET DEFAULT nextval('public.jobs_id_seq'::regclass);


--
-- Name: media id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.media ALTER COLUMN id SET DEFAULT nextval('public.media_id_seq'::regclass);


--
-- Name: media_types id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.media_types ALTER COLUMN id SET DEFAULT nextval('public.media_types_id_seq'::regclass);


--
-- Name: merchant_account_service id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.merchant_account_service ALTER COLUMN id SET DEFAULT nextval('public.merchant_account_service_id_seq'::regclass);


--
-- Name: merchant_accounts id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.merchant_accounts ALTER COLUMN id SET DEFAULT nextval('public.merchant_accounts_id_seq'::regclass);


--
-- Name: migrations id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.migrations ALTER COLUMN id SET DEFAULT nextval('public.migrations_id_seq'::regclass);


--
-- Name: operation_account_test id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operation_account_test ALTER COLUMN id SET DEFAULT nextval('public.operation_account_test_id_seq'::regclass);


--
-- Name: operation_account_type_transaction id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operation_account_type_transaction ALTER COLUMN id SET DEFAULT nextval('public.operation_account_type_transaction_id_seq'::regclass);


--
-- Name: operation_accounts id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operation_accounts ALTER COLUMN id SET DEFAULT nextval('public.operation_accounts_id_seq'::regclass);


--
-- Name: operator_service id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operator_service ALTER COLUMN id SET DEFAULT nextval('public.operator_service_id_seq'::regclass);


--
-- Name: operator_type_transaction id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operator_type_transaction ALTER COLUMN id SET DEFAULT nextval('public.operator_type_transaction_id_seq'::regclass);


--
-- Name: operators id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operators ALTER COLUMN id SET DEFAULT nextval('public.operators_id_seq'::regclass);


--
-- Name: permissions id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.permissions ALTER COLUMN id SET DEFAULT nextval('public.permissions_id_seq'::regclass);


--
-- Name: personal_access_tokens id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.personal_access_tokens ALTER COLUMN id SET DEFAULT nextval('public.personal_access_tokens_id_seq'::regclass);


--
-- Name: profile_validations id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.profile_validations ALTER COLUMN id SET DEFAULT nextval('public.profile_validations_id_seq'::regclass);


--
-- Name: repatriation_account_types id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_account_types ALTER COLUMN id SET DEFAULT nextval('public.repatriation_account_types_id_seq'::regclass);


--
-- Name: repatriation_accounts id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_accounts ALTER COLUMN id SET DEFAULT nextval('public.repatriation_accounts_id_seq'::regclass);


--
-- Name: repatriation_fee_schedules id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_fee_schedules ALTER COLUMN id SET DEFAULT nextval('public.repatriation_fee_schedules_id_seq'::regclass);


--
-- Name: repatriation_operations id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_operations ALTER COLUMN id SET DEFAULT nextval('public.repatriation_operations_id_seq'::regclass);


--
-- Name: repatriation_operators id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_operators ALTER COLUMN id SET DEFAULT nextval('public.repatriation_operators_id_seq'::regclass);


--
-- Name: repatriation_requests id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_requests ALTER COLUMN id SET DEFAULT nextval('public.repatriation_requests_id_seq'::regclass);


--
-- Name: repatriation_transactions id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_transactions ALTER COLUMN id SET DEFAULT nextval('public.repatriation_transactions_id_seq'::regclass);


--
-- Name: roles id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.roles ALTER COLUMN id SET DEFAULT nextval('public.roles_id_seq'::regclass);


--
-- Name: services id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.services ALTER COLUMN id SET DEFAULT nextval('public.services_id_seq'::regclass);


--
-- Name: tests id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.tests ALTER COLUMN id SET DEFAULT nextval('public.tests_id_seq'::regclass);


--
-- Name: transaction id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.transaction ALTER COLUMN id SET DEFAULT nextval('public.transaction_id_seq'::regclass);


--
-- Name: transaction_event id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.transaction_event ALTER COLUMN id SET DEFAULT nextval('public.transaction_event_id_seq'::regclass);


--
-- Name: transaction_history id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.transaction_history ALTER COLUMN id SET DEFAULT nextval('public.transaction_history_id_seq'::regclass);


--
-- Name: transaction_test id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.transaction_test ALTER COLUMN id SET DEFAULT nextval('public.transaction_test_id_seq'::regclass);


--
-- Name: transaction_url id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.transaction_url ALTER COLUMN id SET DEFAULT nextval('public.transaction_url_id_seq'::regclass);


--
-- Name: type_transactions id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.type_transactions ALTER COLUMN id SET DEFAULT nextval('public.type_transactions_id_seq'::regclass);


--
-- Name: urls id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.urls ALTER COLUMN id SET DEFAULT nextval('public.urls_id_seq'::regclass);


--
-- Name: users id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.users ALTER COLUMN id SET DEFAULT nextval('public.users_id_seq'::regclass);


--
-- Name: verification_codes id; Type: DEFAULT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.verification_codes ALTER COLUMN id SET DEFAULT nextval('public.verification_codes_id_seq'::regclass);


--
-- Data for Name: api_merchant_account; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.api_merchant_account (id, api_id, merchant_account_id, code_url, environment, created_at, updated_at) FROM stdin;
1	1	1	2BDVF3IC1SXX81NB	TEST	2024-09-11 11:45:57	2024-09-11 11:45:57
2	2	1	EQFQLFI9PHRMS45X	TEST	2024-09-11 11:45:57	2024-09-11 11:45:57
3	3	1	XNTEOBNKY3YIX557	TEST	2024-09-11 11:45:57	2024-09-11 11:45:57
4	4	1	JTO7OUZGODFIT5IP	TEST	2024-09-11 11:45:57	2024-09-11 11:45:57
5	1	2	P7W5TUSS3EWSOSUW	TEST	2024-09-11 11:51:02	2024-09-11 11:51:02
6	2	2	6SZNFHBPGXUPDRSP	TEST	2024-09-11 11:51:02	2024-09-11 11:51:02
7	3	2	JBZR2PJDBKEUEPJQ	TEST	2024-09-11 11:51:02	2024-09-11 11:51:02
8	4	2	YCGABHWZZKM6A5RO	TEST	2024-09-11 11:51:02	2024-09-11 11:51:02
9	1	3	X3GZVNLP2SP2TDCU	TEST	2024-09-11 15:11:08	2024-09-11 15:11:08
10	2	3	A6SXSCGU1MQ9O0VP	TEST	2024-09-11 15:11:08	2024-09-11 15:11:08
11	3	3	NDGFLKY0P8SVZDO1	TEST	2024-09-11 15:11:08	2024-09-11 15:11:08
12	4	3	E8JIGNLWIYKACUYJ	TEST	2024-09-11 15:11:08	2024-09-11 15:11:08
45	1	2	HF8AUG1VXALLJIXO	PRODUCTION	2024-09-18 11:46:13	2024-09-18 11:46:13
46	2	2	FVT4X153XEI7FW4E	PRODUCTION	2024-09-18 11:46:13	2024-09-18 11:46:13
47	3	2	Y82MEBTTV2GO2UQN	PRODUCTION	2024-09-18 11:46:13	2024-09-18 11:46:13
48	4	2	HOTCUOMNVDA27PHT	PRODUCTION	2024-09-18 11:46:13	2024-09-18 11:46:13
49	1	4	XJLXMM37TSEUM9GP	TEST	2024-09-20 08:08:29	2024-09-20 08:08:29
50	2	4	GTWLYYLSVNFDDIIC	TEST	2024-09-20 08:08:29	2024-09-20 08:08:29
51	3	4	KUTROSATTGEKYRZL	TEST	2024-09-20 08:08:29	2024-09-20 08:08:29
52	4	4	FVQEYD0ZBPRZMIIX	TEST	2024-09-20 08:08:29	2024-09-20 08:08:29
53	1	5	OVPOOFFGJYWBFKXO	TEST	2024-09-20 09:29:01	2024-09-20 09:29:01
54	2	5	WKT3PRFUZBRSJJDH	TEST	2024-09-20 09:29:01	2024-09-20 09:29:01
55	3	5	PHFIPYPABJEWSMHV	TEST	2024-09-20 09:29:01	2024-09-20 09:29:01
56	4	5	BADDCFGKSZCFY80C	TEST	2024-09-20 09:29:01	2024-09-20 09:29:01
\.


--
-- Data for Name: apis; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.apis (id, name, description, active, created_at, updated_at, path, "order") FROM stdin;
1	REST	Consequuntur nostrum quis omnis eligendi. Consequatur assumenda ab ullam. Sint tenetur in debitis.	t	2024-09-11 11:36:28	2024-09-11 11:36:28	rest	1
2	LINK	Facere et nulla quia inventore tempora. Soluta sint provident minus. Et repellendus sed temporibus odio corporis.	t	2024-09-11 11:36:28	2024-09-11 11:36:28	link	2
3	CHECK BALANCE	Eaque ipsam possimus explicabo nemo. Accusantium quidem in commodi et qui. Ad voluptatem unde reiciendis sit commodi numquam aperiam. Fuga iure rem totam reprehenderit sit similique nobis.	f	2024-09-11 11:36:28	2024-09-11 11:36:28	balance	3
4	CHECK STATUS	Tempora ab eos consequatur quas. Pariatur facilis reiciendis exercitationem at est in. Aliquid consequuntur impedit deleniti nemo. Commodi impedit aut dolores nemo.	f	2024-09-11 11:36:28	2024-09-11 11:36:28	status	4
\.


--
-- Data for Name: cache; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.cache (key, value, expiration) FROM stdin;
lv:v3.8.1:file:c09b4d20-laravel-2024-08-08.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1726737153
lv:v3.11.1:file:f9051415-laravel-2024-09-18.log:metadata	a:8:{s:4:"type";s:7:"laravel";s:4:"name";s:22:"laravel-2024-09-18.log";s:4:"path";s:70:"/var/www/html/api-backoffice-admin/storage/logs/laravel-2024-09-18.log";s:4:"size";i:214895;s:18:"earliest_timestamp";i:1726649824;s:16:"latest_timestamp";i:1726655965;s:26:"last_scanned_file_position";i:214895;s:15:"related_indices";a:1:{s:8:"ecf8427e";a:2:{s:5:"query";N;s:26:"last_scanned_file_position";i:214895;}}}	1727429993
lv:v3.10.1:file:f222f42e-laravel-2024-09-16.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1727258204
lv:v3.10.1:file:5f7eeb22-laravel-2024-09-12.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1727258204
lv:v3.10.1:file:f4995ebc-laravel-2024-08-12.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1727258204
lv:v3.10.1:file:daf17fa2-laravel-2024-08-08.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1727258204
lv:v3.10.1:file:15a34389-laravel-2024-08-05.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1727258204
lv:v3.10.1:file:8e9ea18c-laravel-2024-08-01.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1727258204
lv:v3.10.1:file:e348ef6c-laravel-2024-07-30.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1727258204
lv:v3.10.1:file:f8f42b03-laravel-2024-07-25.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1727258204
lv:v3.10.1:file:f9051415-laravel-2024-09-18.log:ecf8427e:chunk:0	a:4:{i:1726649824;a:1:{s:4:"INFO";a:1:{i:0;i:0;}}i:1726653893;a:1:{s:5:"ERROR";a:1:{i:1;i:409;}}i:1726655381;a:1:{s:5:"ERROR";a:1:{i:2;i:22962;}}i:1726655472;a:1:{s:5:"ERROR";a:1:{i:3;i:45740;}}}	1727260284
lv:v3.10.1:file:f9051415-laravel-2024-09-18.log:ecf8427e:metadata	a:9:{s:5:"query";N;s:10:"identifier";s:8:"ecf8427e";s:26:"last_scanned_file_position";i:54989;s:18:"last_scanned_index";i:4;s:24:"next_log_index_to_create";i:4;s:14:"max_chunk_size";i:50000;s:19:"current_chunk_index";i:0;s:17:"chunk_definitions";a:0:{}s:24:"current_chunk_definition";a:5:{s:5:"index";i:0;s:4:"size";i:4;s:18:"earliest_timestamp";i:1726649824;s:16:"latest_timestamp";i:1726655472;s:12:"level_counts";a:2:{s:4:"INFO";i:1;s:5:"ERROR";i:3;}}}	1727260284
lv:v3.10.1:file:f9051415-laravel-2024-09-18.log:metadata	a:8:{s:4:"type";s:7:"laravel";s:4:"name";s:22:"laravel-2024-09-18.log";s:4:"path";s:70:"/var/www/html/api-backoffice-admin/storage/logs/laravel-2024-09-18.log";s:4:"size";i:54989;s:18:"earliest_timestamp";i:1726649824;s:16:"latest_timestamp";i:1726655472;s:26:"last_scanned_file_position";i:54989;s:15:"related_indices";a:1:{s:8:"ecf8427e";a:2:{s:5:"query";N;s:26:"last_scanned_file_position";i:54989;}}}	1727260284
lv:v3.11.1:file:f9051415-laravel-2024-09-18.log:ecf8427e:chunk:0	a:7:{i:1726649824;a:1:{s:4:"INFO";a:1:{i:0;i:0;}}i:1726653893;a:1:{s:5:"ERROR";a:1:{i:1;i:409;}}i:1726655381;a:1:{s:5:"ERROR";a:1:{i:2;i:22962;}}i:1726655472;a:1:{s:5:"ERROR";a:1:{i:3;i:45740;}}i:1726655668;a:1:{s:5:"ERROR";a:3:{i:4;i:54989;i:5;i:61133;i:6;i:88381;}}i:1726655687;a:1:{s:5:"ERROR";a:3:{i:7;i:108034;i:8;i:114178;i:9;i:141426;}}i:1726655965;a:1:{s:5:"ERROR";a:3:{i:10;i:161079;i:11;i:167414;i:12;i:195242;}}}	1727429993
lv:v3.11.1:file:f222f42e-laravel-2024-09-16.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1727260581
lv:v3.11.1:file:5f7eeb22-laravel-2024-09-12.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1727260581
lv:v3.11.1:file:f4995ebc-laravel-2024-08-12.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1727260581
lv:v3.11.1:file:daf17fa2-laravel-2024-08-08.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1727260581
lv:v3.11.1:file:15a34389-laravel-2024-08-05.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1727260581
lv:v3.11.1:file:8e9ea18c-laravel-2024-08-01.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1727260581
lv:v3.11.1:file:e348ef6c-laravel-2024-07-30.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1727260581
lv:v3.11.1:file:f8f42b03-laravel-2024-07-25.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1727260581
lv:v3.11.1:file:f9051415-laravel-2024-09-18.log:ecf8427e:metadata	a:9:{s:5:"query";N;s:10:"identifier";s:8:"ecf8427e";s:26:"last_scanned_file_position";i:214895;s:18:"last_scanned_index";i:13;s:24:"next_log_index_to_create";i:13;s:14:"max_chunk_size";i:50000;s:19:"current_chunk_index";i:0;s:17:"chunk_definitions";a:0:{}s:24:"current_chunk_definition";a:5:{s:5:"index";i:0;s:4:"size";i:13;s:18:"earliest_timestamp";i:1726649824;s:16:"latest_timestamp";i:1726655965;s:12:"level_counts";a:2:{s:4:"INFO";i:1;s:5:"ERROR";i:12;}}}	1727429993
lv:v3.11.1:file:02fcfb79-laravel-2024-09-22.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1727688270
lv:v3.11.1:file:9bff19fd-laravel-2024-09-20.log:metadata	a:1:{s:4:"type";s:7:"laravel";}	1727688270
lv:v3.8.1:file:d8384612-laravel-2024-09-24.log:ecf8427e:chunk:0	a:1:{i:1727174267;a:2:{s:4:"INFO";a:4:{i:0;i:0;i:1;i:827;i:2;i:2368;i:3;i:3013;}s:5:"ERROR";a:3:{i:4;i:3523;i:5;i:3623;i:6;i:3695;}}}	1727779072
lv:v3.8.1:file:d8384612-laravel-2024-09-24.log:ecf8427e:metadata	a:9:{s:5:"query";N;s:10:"identifier";s:8:"ecf8427e";s:26:"last_scanned_file_position";i:9734;s:18:"last_scanned_index";i:7;s:24:"next_log_index_to_create";i:7;s:14:"max_chunk_size";i:50000;s:19:"current_chunk_index";i:0;s:17:"chunk_definitions";a:0:{}s:24:"current_chunk_definition";a:5:{s:5:"index";i:0;s:4:"size";i:7;s:18:"earliest_timestamp";i:1727174267;s:16:"latest_timestamp";i:1727174267;s:12:"level_counts";a:2:{s:4:"INFO";i:4;s:5:"ERROR";i:3;}}}	1727779072
lv:v3.8.1:file:d8384612-laravel-2024-09-24.log:metadata	a:8:{s:4:"type";s:7:"laravel";s:4:"name";s:22:"laravel-2024-09-24.log";s:4:"path";s:70:"/var/www/html/api-security-control/storage/logs/laravel-2024-09-24.log";s:4:"size";i:9734;s:18:"earliest_timestamp";i:1727174267;s:16:"latest_timestamp";i:1727174267;s:26:"last_scanned_file_position";i:9734;s:15:"related_indices";a:1:{s:8:"ecf8427e";a:2:{s:5:"query";N;s:26:"last_scanned_file_position";i:9734;}}}	1727779072
\.


--
-- Data for Name: cache_locks; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.cache_locks (key, owner, expiration) FROM stdin;
\.


--
-- Data for Name: callback; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.callback (id, airtel_money_id, code, message, reference_id, status_code) FROM stdin;
\.


--
-- Data for Name: cities; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.cities (id, uuid, name, country_id, created_at, updated_at) FROM stdin;
1	61fea4e6-be4c-4c0a-ba78-58e25194062d	Akanda	1	\N	\N
4	9d15ce84-63ea-4604-915f-b1642d08492c	Bitam	1	2024-09-24 10:24:06	2024-09-24 10:24:06
5	9d15ce84-64e0-4e99-8a18-d63185484275	Bifoun	1	2024-09-24 10:24:06	2024-09-24 10:24:06
6	9d15ce84-64e7-425a-978f-f75de3b62a61	Booué	1	2024-09-24 10:24:06	2024-09-24 10:24:06
7	9d15ce84-64eb-4203-a1af-cae9c4d36738	Cocobeach	1	2024-09-24 10:24:06	2024-09-24 10:24:06
8	9d15ce84-64ef-4ade-bcfc-5f3a5b904e70	Doussala	1	2024-09-24 10:24:06	2024-09-24 10:24:06
9	9d15ce84-64f2-43c2-966a-54abe2b664d9	Fougamou	1	2024-09-24 10:24:06	2024-09-24 10:24:06
10	9d15ce84-64f6-461f-b2b0-7f382805dc62	Franceville	1	2024-09-24 10:24:06	2024-09-24 10:24:06
11	9d15ce84-64f9-46af-9e44-e97f1903c3ea	Gamba	1	2024-09-24 10:24:06	2024-09-24 10:24:06
12	9d15ce84-64fc-457a-bf33-808d86d700d1	Kango	1	2024-09-24 10:24:06	2024-09-24 10:24:06
13	9d15ce84-6500-443f-a89b-5058ae792f17	Koulamoutou	1	2024-09-24 10:24:06	2024-09-24 10:24:06
14	9d15ce84-6503-46db-97f7-1139fcd11ecf	Lambaréné	1	2024-09-24 10:24:06	2024-09-24 10:24:06
15	9d15ce84-6506-4b64-a61b-c8586b19f796	Lastourville	1	2024-09-24 10:24:06	2024-09-24 10:24:06
16	9d15ce84-650a-430b-97ed-dfb35230db6e	Lékoni	1	2024-09-24 10:24:06	2024-09-24 10:24:06
2	8532b4e4-1fe1-41a6-83d6-d987b4ab9aee	Libreville	1	\N	2024-09-24 10:24:06
18	9d15ce84-6510-46b2-b5c9-5ff140d9553b	Makokou	1	2024-09-24 10:24:06	2024-09-24 10:24:06
19	9d15ce84-6513-4fb6-aae8-f750d926aa6b	Mandji	1	2024-09-24 10:24:06	2024-09-24 10:24:06
20	9d15ce84-6517-4828-8bd7-9018be48f72e	Mayumba	1	2024-09-24 10:24:06	2024-09-24 10:24:06
21	9d15ce84-651a-47fa-954d-c6fd1c6b0357	Mékambo	1	2024-09-24 10:24:06	2024-09-24 10:24:06
22	9d15ce84-651d-4613-b762-ff4f9797741a	Minvoul	1	2024-09-24 10:24:06	2024-09-24 10:24:06
23	9d15ce84-6520-4740-8e28-e49873af2bd2	Mitzic	1	2024-09-24 10:24:06	2024-09-24 10:24:06
24	9d15ce84-6523-46da-854b-5bc4d54b3154	Moanda	1	2024-09-24 10:24:06	2024-09-24 10:24:06
25	9d15ce84-6526-45e8-b066-f00251d5b20d	Mouila	1	2024-09-24 10:24:06	2024-09-24 10:24:06
26	9d15ce84-652a-498c-a6a4-47439d966ec6	Mounana	1	2024-09-24 10:24:06	2024-09-24 10:24:06
27	9d15ce84-652d-4132-9927-55cf7eeb73b5	Ndendé	1	2024-09-24 10:24:06	2024-09-24 10:24:06
28	9d15ce84-6530-4fd0-8d0a-6aa9fc70800f	Ndjolé	1	2024-09-24 10:24:06	2024-09-24 10:24:06
29	9d15ce84-6533-4228-94a0-cb89a4edea43	Nkan	1	2024-09-24 10:24:06	2024-09-24 10:24:06
30	9d15ce84-6536-4c2b-abfa-6224e3a75091	Ntoum	1	2024-09-24 10:24:06	2024-09-24 10:24:06
31	9d15ce84-653a-486c-b022-882429ddcc5e	Okondja	1	2024-09-24 10:24:06	2024-09-24 10:24:06
32	9d15ce84-653d-410b-84e9-99b7cd622e45	Omboué	1	2024-09-24 10:24:06	2024-09-24 10:24:06
3	cfb4b83b-025b-49bc-9dc0-692e15487dd1	Owendo	1	\N	2024-09-24 10:24:06
34	9d15ce84-6543-4891-b850-ae68de1c11e6	Oyem	1	2024-09-24 10:24:06	2024-09-24 10:24:06
35	9d15ce84-6547-4d60-bbd9-c5e97dee085f	Port-Gentil	1	2024-09-24 10:24:06	2024-09-24 10:24:06
36	9d15ce84-654a-433a-9bbe-6b8eeb1c3d43	Tchibanga	1	2024-09-24 10:24:06	2024-09-24 10:24:06
37	9d15ce84-654d-4aff-9fad-b2eb43d383f2	Tsogni	1	2024-09-24 10:24:06	2024-09-24 10:24:06
\.


--
-- Data for Name: countries; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.countries (id, uuid, name, iso_code, active, created_at, updated_at) FROM stdin;
1	a3ce1e30-770d-4a5d-ade6-79eaec6a2b0c	Gabon	GA	t	\N	\N
2	455e29b3-d710-4da2-b40c-5a7e7fb3e039	Cameroun	CM	f	\N	\N
3	ac843b96-3cc1-462e-8db9-428e59c96775	Côte d'Ivoire	CI	f	\N	\N
\.


--
-- Data for Name: failed_jobs; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.failed_jobs (id, uuid, connection, queue, payload, exception, failed_at) FROM stdin;
\.


--
-- Data for Name: fee_schedules; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.fee_schedules (id, min, max, fixed_part, variable_part, variable_part_cap, active, operator_id, created_at, updated_at, repatriation_account_type_id, operation_account_id, type_transaction_id, operator_code, type_transaction_code, repatriation_account_id) FROM stdin;
1	100	10000	0	1	1000	t	1	2024-09-16 11:36:47	2024-09-16 11:36:47	\N	\N	1	AIRTEL_MONEY	PAYMENT	\N
2	100	10000	0	1	1000	t	1	2024-09-16 11:36:47	2024-09-16 11:36:47	\N	\N	2	AIRTEL_MONEY	GIVE_CHANGE	\N
3	100	10000	0	0	1000	t	1	2024-09-16 11:36:47	2024-09-16 11:36:47	\N	\N	1	MOOV_MONEY	PAYMENT	\N
4	100	10000	0	0	1000	t	1	2024-09-16 11:36:47	2024-09-16 11:36:47	\N	\N	2	MOOV_MONEY	GIVE_CHANGE	\N
\.


--
-- Data for Name: industry_sectors; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.industry_sectors (id, uuid, name, description, created_at, updated_at) FROM stdin;
2	7aa47ab4-8f5e-4a9d-85e7-456edf0257e7	Technologies de l'information et de la communication	\N	\N	\N
3	9cc58702-bc98-4739-8665-2a7ad4e20759	Santé et services sociaux	\N	\N	\N
4	93feee09-fc4a-4778-b055-3481b6047726	Finance et assurance	\N	\N	\N
5	306b0975-a5fe-4ff2-8bfe-29a3248355fb	Construction	\N	\N	\N
6	9d15ce95-fc03-45e6-aebb-c532867e063a	Agroalimentaire	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
7	9d15ce95-fce9-4a6d-96d0-e7e3d145526d	Banque et Assurance	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
8	9d15ce95-fcef-4d71-b8f0-3b3cc717a80a	Bois	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
9	9d15ce95-fcf3-4223-97aa-87f541afc3a7	BTP	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
10	9d15ce95-fcf7-4a9a-a9a1-e1a7e60c262a	Chimie et Parachimie	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
1	d0b759d6-d446-4872-a403-28ca691527c1	Commerce	\N	\N	2024-09-24 10:24:18
12	9d15ce95-fcff-4b27-a4ed-93afdcaacb16	Communication	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
13	9d15ce95-fd02-499d-a5f5-86d74bd7ea95	Distribution	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
14	9d15ce95-fd06-4729-ac07-285c017dfa8b	Électronique et Électricité	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
15	9d15ce95-fd09-4f9e-8efb-b5f88699c40f	Études et conseils	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
16	9d15ce95-fd0c-476b-97dd-5a05229a874a	Imprimerie, Édition et Bibliothèque	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
17	9d15ce95-fd10-4f45-b5c8-e7b6e057384e	Industrie	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
18	9d15ce95-fd13-42d5-9dbf-07f30694b6e7	Informatique	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
19	9d15ce95-fd17-41dc-9e31-e7e1ad725211	Logistique	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
20	9d15ce95-fd1a-4456-a333-68836fa1d3ae	Machines et équipements	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
21	9d15ce95-fd1d-4efd-8fe8-ec06d1ace8b0	Matériaux de construction	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
22	9d15ce95-fd21-4998-a201-3958a8ebd472	Métallurgie et métal	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
23	9d15ce95-fd24-40e1-bca0-4f4d3de72a8a	Multimédia	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
24	9d15ce95-fd27-4a37-a4ad-48a1bf58404b	Négoce	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
25	9d15ce95-fd2b-4cb4-b2f2-38f1c09d21be	Paiement en ligne	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
26	9d15ce95-fd2e-4f74-8686-ac16aca72fe1	Papier et Carton	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
27	9d15ce95-fd31-41f0-a864-fc1c0974a8f6	Pharmaceutique	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
28	9d15ce95-fd34-460a-acb6-fe8368556e2d	Plastique et Caoutchouc	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
29	9d15ce95-fd38-478b-b0b7-6c76c883d858	Services aux entreprises	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
30	9d15ce95-fd3b-4c37-a677-8929d5ba047c	Télécoms	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
31	9d15ce95-fd3e-4f3b-a8ab-ef1f98f1cac6	Textile, Habillement et Chaussure	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
32	9d15ce95-fd42-4362-87e5-905dcfb64019	Transports et Automobile	\N	2024-09-24 10:24:18	2024-09-24 10:24:18
\.


--
-- Data for Name: ip_addresses; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.ip_addresses (id, uuid, ip, active, operator_id, merchant_account_id, created_at, updated_at, operator_code) FROM stdin;
1	9d0dd337-e00e-4233-8b43-0732b9460ab6	192.1.78.5	t	\N	5	2024-09-20 11:10:37	2024-09-20 11:11:08	\N
2	9d15d3bd-7814-4308-a58d-4e429540a21e	192.168.11.200	t	\N	2	2024-09-24 10:38:42	2024-09-24 11:47:22	\N
3	9d18e4a3-d7bd-45bf-8378-81f412bdacca	178.32.10.5	t	\N	1	2024-09-25 23:13:27	2024-09-25 23:13:27	\N
\.


--
-- Data for Name: job_batches; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.job_batches (id, name, total_jobs, pending_jobs, failed_jobs, failed_job_ids, options, cancelled_at, created_at, finished_at) FROM stdin;
\.


--
-- Data for Name: jobs; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.jobs (id, queue, payload, attempts, reserved_at, available_at, created_at) FROM stdin;
1	default	{"uuid":"b51b3098-fa75-454b-a493-e18f283ce5be","displayName":"App\\\\Listeners\\\\ProfileValidationListener","job":"Illuminate\\\\Queue\\\\CallQueuedHandler@call","maxTries":3,"maxExceptions":null,"failOnTimeout":false,"backoff":null,"timeout":null,"retryUntil":null,"data":{"commandName":"Illuminate\\\\Events\\\\CallQueuedListener","command":"O:36:\\"Illuminate\\\\Events\\\\CallQueuedListener\\":20:{s:5:\\"class\\";s:39:\\"App\\\\Listeners\\\\ProfileValidationListener\\";s:6:\\"method\\";s:6:\\"handle\\";s:4:\\"data\\";a:1:{i:0;O:32:\\"App\\\\Events\\\\ProfileValidatedEvent\\":2:{s:15:\\"merchantAccount\\";O:26:\\"App\\\\Models\\\\MerchantAccount\\":30:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:17:\\"merchant_accounts\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:0:{}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:18:{s:2:\\"id\\";i:1;s:12:\\"company_name\\";s:11:\\"MONECTYSLAB\\";s:21:\\"company_creation_date\\";s:10:\\"2024-09-15\\";s:8:\\"nickname\\";s:8:\\"MONECTYS\\";s:5:\\"email\\";s:22:\\"khaled.ouro@bakoai.pro\\";s:5:\\"phone\\";s:9:\\"062389452\\";s:4:\\"slug\\";s:13:\\"MR_1726051557\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:5;s:7:\\"city_id\\";i:1;s:8:\\"owner_id\\";i:2;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:45:57\\";s:10:\\"updated_at\\";s:19:\\"2024-09-16 09:54:37\\";s:3:\\"nif\\";s:13:\\"82734612ZERIU\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";O:25:\\"Illuminate\\\\Support\\\\Carbon\\":4:{s:4:\\"date\\";s:26:\\"2024-09-16 09:54:37.075569\\";s:13:\\"timezone_type\\";i:3;s:8:\\"timezone\\";s:17:\\"Africa\\/Libreville\\";s:18:\\"dumpDateProperties\\";a:2:{s:4:\\"date\\";s:26:\\"2024-09-16 09:54:37.075569\\";s:8:\\"timezone\\";s:17:\\"Africa\\/Libreville\\";}}s:12:\\"in_live_mode\\";b:0;}s:11:\\"\\u0000*\\u0000original\\";a:18:{s:2:\\"id\\";i:1;s:12:\\"company_name\\";s:11:\\"MONECTYSLAB\\";s:21:\\"company_creation_date\\";s:10:\\"2024-09-15\\";s:8:\\"nickname\\";s:8:\\"MONECTYS\\";s:5:\\"email\\";s:22:\\"khaled.ouro@bakoai.pro\\";s:5:\\"phone\\";s:9:\\"062389452\\";s:4:\\"slug\\";s:13:\\"MR_1726051557\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:5;s:7:\\"city_id\\";i:1;s:8:\\"owner_id\\";i:2;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:45:57\\";s:10:\\"updated_at\\";s:19:\\"2024-09-16 09:54:37\\";s:3:\\"nif\\";s:13:\\"82734612ZERIU\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";r:36;s:12:\\"in_live_mode\\";b:0;}s:10:\\"\\u0000*\\u0000changes\\";a:3:{s:10:\\"updated_at\\";s:19:\\"2024-09-16 09:54:37\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";r:36;}s:8:\\"\\u0000*\\u0000casts\\";a:3:{s:6:\\"active\\";s:7:\\"boolean\\";s:21:\\"company_creation_date\\";s:4:\\"date\\";s:14:\\"profile_status\\";s:23:\\"App\\\\Enums\\\\ProfileStatus\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:1:{s:5:\\"owner\\";O:15:\\"App\\\\Models\\\\User\\":33:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:5:\\"users\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:1:{i:0;s:15:\\"merchantAccount\\";}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:13:{s:2:\\"id\\";i:2;s:9:\\"firstname\\";s:6:\\"Khaled\\";s:8:\\"lastname\\";s:9:\\"OURO-AKPO\\";s:5:\\"email\\";s:22:\\"khaled.ouro@bakoai.pro\\";s:5:\\"phone\\";s:9:\\"062380452\\";s:17:\\"email_verified_at\\";s:19:\\"2024-09-11 11:45:44\\";s:8:\\"password\\";s:60:\\"$2y$12$5GMqfZPOqTqFfLcDzkb4E.SvtEW9pud0tb.UK3Uo53ttXc5CWuVZW\\";s:6:\\"active\\";b:1;s:14:\\"remember_token\\";N;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:45:12\\";s:10:\\"updated_at\\";s:19:\\"2024-09-11 11:45:57\\";s:4:\\"uuid\\";s:36:\\"9cfbc4b9-e085-4208-a155-8aced7755eeb\\";s:9:\\"parent_id\\";N;}s:11:\\"\\u0000*\\u0000original\\";a:13:{s:2:\\"id\\";i:2;s:9:\\"firstname\\";s:6:\\"Khaled\\";s:8:\\"lastname\\";s:9:\\"OURO-AKPO\\";s:5:\\"email\\";s:22:\\"khaled.ouro@bakoai.pro\\";s:5:\\"phone\\";s:9:\\"062380452\\";s:17:\\"email_verified_at\\";s:19:\\"2024-09-11 11:45:44\\";s:8:\\"password\\";s:60:\\"$2y$12$5GMqfZPOqTqFfLcDzkb4E.SvtEW9pud0tb.UK3Uo53ttXc5CWuVZW\\";s:6:\\"active\\";b:1;s:14:\\"remember_token\\";N;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:45:12\\";s:10:\\"updated_at\\";s:19:\\"2024-09-11 11:45:57\\";s:4:\\"uuid\\";s:36:\\"9cfbc4b9-e085-4208-a155-8aced7755eeb\\";s:9:\\"parent_id\\";N;}s:10:\\"\\u0000*\\u0000changes\\";a:0:{}s:8:\\"\\u0000*\\u0000casts\\";a:2:{s:17:\\"email_verified_at\\";s:8:\\"datetime\\";s:8:\\"password\\";s:6:\\"hashed\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:1:{s:15:\\"merchantAccount\\";O:26:\\"App\\\\Models\\\\MerchantAccount\\":30:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:17:\\"merchant_accounts\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:0:{}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:18:{s:2:\\"id\\";i:1;s:12:\\"company_name\\";s:11:\\"MONECTYSLAB\\";s:21:\\"company_creation_date\\";s:10:\\"2024-09-15\\";s:8:\\"nickname\\";s:8:\\"MONECTYS\\";s:5:\\"email\\";s:22:\\"khaled.ouro@bakoai.pro\\";s:5:\\"phone\\";s:9:\\"062389452\\";s:4:\\"slug\\";s:13:\\"MR_1726051557\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:5;s:7:\\"city_id\\";i:1;s:8:\\"owner_id\\";i:2;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:45:57\\";s:10:\\"updated_at\\";s:19:\\"2024-09-16 09:54:37\\";s:3:\\"nif\\";s:13:\\"82734612ZERIU\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";s:19:\\"2024-09-16 09:54:37\\";s:12:\\"in_live_mode\\";b:0;}s:11:\\"\\u0000*\\u0000original\\";a:18:{s:2:\\"id\\";i:1;s:12:\\"company_name\\";s:11:\\"MONECTYSLAB\\";s:21:\\"company_creation_date\\";s:10:\\"2024-09-15\\";s:8:\\"nickname\\";s:8:\\"MONECTYS\\";s:5:\\"email\\";s:22:\\"khaled.ouro@bakoai.pro\\";s:5:\\"phone\\";s:9:\\"062389452\\";s:4:\\"slug\\";s:13:\\"MR_1726051557\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:5;s:7:\\"city_id\\";i:1;s:8:\\"owner_id\\";i:2;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:45:57\\";s:10:\\"updated_at\\";s:19:\\"2024-09-16 09:54:37\\";s:3:\\"nif\\";s:13:\\"82734612ZERIU\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";s:19:\\"2024-09-16 09:54:37\\";s:12:\\"in_live_mode\\";b:0;}s:10:\\"\\u0000*\\u0000changes\\";a:0:{}s:8:\\"\\u0000*\\u0000casts\\";a:3:{s:6:\\"active\\";s:7:\\"boolean\\";s:21:\\"company_creation_date\\";s:4:\\"date\\";s:14:\\"profile_status\\";s:23:\\"App\\\\Enums\\\\ProfileStatus\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:0:{}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:0;s:9:\\"\\u0000*\\u0000hidden\\";a:0:{}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:0:{}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}}}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:1;s:9:\\"\\u0000*\\u0000hidden\\";a:2:{i:0;s:8:\\"password\\";i:1;s:14:\\"remember_token\\";}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:7:{i:0;s:9:\\"firstname\\";i:1;s:8:\\"lastname\\";i:2;s:5:\\"email\\";i:3;s:17:\\"email_verified_at\\";i:4;s:5:\\"phone\\";i:5;s:8:\\"password\\";i:6;s:6:\\"active\\";}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}s:19:\\"\\u0000*\\u0000authPasswordName\\";s:8:\\"password\\";s:20:\\"\\u0000*\\u0000rememberTokenName\\";s:14:\\"remember_token\\";s:14:\\"\\u0000*\\u0000accessToken\\";N;}}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:0;s:9:\\"\\u0000*\\u0000hidden\\";a:0:{}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:0:{}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}}s:10:\\"isRejected\\";b:0;}}s:5:\\"tries\\";i:3;s:13:\\"maxExceptions\\";N;s:7:\\"backoff\\";N;s:10:\\"retryUntil\\";N;s:7:\\"timeout\\";N;s:13:\\"failOnTimeout\\";b:0;s:17:\\"shouldBeEncrypted\\";b:0;s:3:\\"job\\";N;s:10:\\"connection\\";N;s:5:\\"queue\\";N;s:5:\\"delay\\";N;s:11:\\"afterCommit\\";N;s:10:\\"middleware\\";a:0:{}s:7:\\"chained\\";a:0:{}s:15:\\"chainConnection\\";N;s:10:\\"chainQueue\\";N;s:19:\\"chainCatchCallbacks\\";N;}"}}	0	\N	1726476877	1726476877
2	default	{"uuid":"aecad29f-6c2b-4f55-b38f-b1822484cf24","displayName":"App\\\\Listeners\\\\ProfileValidationListener","job":"Illuminate\\\\Queue\\\\CallQueuedHandler@call","maxTries":3,"maxExceptions":null,"failOnTimeout":false,"backoff":null,"timeout":null,"retryUntil":null,"data":{"commandName":"Illuminate\\\\Events\\\\CallQueuedListener","command":"O:36:\\"Illuminate\\\\Events\\\\CallQueuedListener\\":20:{s:5:\\"class\\";s:39:\\"App\\\\Listeners\\\\ProfileValidationListener\\";s:6:\\"method\\";s:6:\\"handle\\";s:4:\\"data\\";a:1:{i:0;O:32:\\"App\\\\Events\\\\ProfileValidatedEvent\\":2:{s:15:\\"merchantAccount\\";O:26:\\"App\\\\Models\\\\MerchantAccount\\":30:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:17:\\"merchant_accounts\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:0:{}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:18:{s:2:\\"id\\";i:2;s:12:\\"company_name\\";s:6:\\"AYIMAN\\";s:21:\\"company_creation_date\\";s:10:\\"2024-05-01\\";s:8:\\"nickname\\";s:6:\\"AYIMAN\\";s:5:\\"email\\";s:36:\\"giovanni.ayimambenwe@monectyslab.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:4:\\"slug\\";s:13:\\"MR_1726051862\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:3;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:3:\\"nif\\";s:7:\\"G122353\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";O:25:\\"Illuminate\\\\Support\\\\Carbon\\":4:{s:4:\\"date\\";s:26:\\"2024-09-18 11:04:45.313555\\";s:13:\\"timezone_type\\";i:3;s:8:\\"timezone\\";s:17:\\"Africa\\/Libreville\\";s:18:\\"dumpDateProperties\\";a:2:{s:4:\\"date\\";s:26:\\"2024-09-18 11:04:45.313555\\";s:8:\\"timezone\\";s:17:\\"Africa\\/Libreville\\";}}s:12:\\"in_live_mode\\";b:0;}s:11:\\"\\u0000*\\u0000original\\";a:18:{s:2:\\"id\\";i:2;s:12:\\"company_name\\";s:6:\\"AYIMAN\\";s:21:\\"company_creation_date\\";s:10:\\"2024-05-01\\";s:8:\\"nickname\\";s:6:\\"AYIMAN\\";s:5:\\"email\\";s:36:\\"giovanni.ayimambenwe@monectyslab.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:4:\\"slug\\";s:13:\\"MR_1726051862\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:3;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:3:\\"nif\\";s:7:\\"G122353\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";r:36;s:12:\\"in_live_mode\\";b:0;}s:10:\\"\\u0000*\\u0000changes\\";a:3:{s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";r:36;}s:8:\\"\\u0000*\\u0000casts\\";a:3:{s:6:\\"active\\";s:7:\\"boolean\\";s:21:\\"company_creation_date\\";s:4:\\"date\\";s:14:\\"profile_status\\";s:23:\\"App\\\\Enums\\\\ProfileStatus\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:1:{s:5:\\"owner\\";O:15:\\"App\\\\Models\\\\User\\":33:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:5:\\"users\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:1:{i:0;s:15:\\"merchantAccount\\";}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:13:{s:2:\\"id\\";i:3;s:9:\\"firstname\\";s:19:\\"Giovanni Ange Ivane\\";s:8:\\"lastname\\";s:11:\\"AYIMAMBENWE\\";s:5:\\"email\\";s:18:\\"gioayima@gmail.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:17:\\"email_verified_at\\";s:19:\\"2024-09-11 11:50:52\\";s:8:\\"password\\";s:60:\\"$2y$12$rMVhwgd2g1FGKC8e2.R7auNMKTEmmEn4G1R.cL4yVzVu\\/ask\\/EyN6\\";s:6:\\"active\\";b:1;s:14:\\"remember_token\\";N;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:50:21\\";s:10:\\"updated_at\\";s:19:\\"2024-09-11 11:51:02\\";s:4:\\"uuid\\";s:36:\\"9cfbc691-05d7-4f50-97b7-70889770d2cf\\";s:9:\\"parent_id\\";N;}s:11:\\"\\u0000*\\u0000original\\";a:13:{s:2:\\"id\\";i:3;s:9:\\"firstname\\";s:19:\\"Giovanni Ange Ivane\\";s:8:\\"lastname\\";s:11:\\"AYIMAMBENWE\\";s:5:\\"email\\";s:18:\\"gioayima@gmail.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:17:\\"email_verified_at\\";s:19:\\"2024-09-11 11:50:52\\";s:8:\\"password\\";s:60:\\"$2y$12$rMVhwgd2g1FGKC8e2.R7auNMKTEmmEn4G1R.cL4yVzVu\\/ask\\/EyN6\\";s:6:\\"active\\";b:1;s:14:\\"remember_token\\";N;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:50:21\\";s:10:\\"updated_at\\";s:19:\\"2024-09-11 11:51:02\\";s:4:\\"uuid\\";s:36:\\"9cfbc691-05d7-4f50-97b7-70889770d2cf\\";s:9:\\"parent_id\\";N;}s:10:\\"\\u0000*\\u0000changes\\";a:0:{}s:8:\\"\\u0000*\\u0000casts\\";a:2:{s:17:\\"email_verified_at\\";s:8:\\"datetime\\";s:8:\\"password\\";s:6:\\"hashed\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:1:{s:15:\\"merchantAccount\\";O:26:\\"App\\\\Models\\\\MerchantAccount\\":30:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:17:\\"merchant_accounts\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:0:{}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:18:{s:2:\\"id\\";i:2;s:12:\\"company_name\\";s:6:\\"AYIMAN\\";s:21:\\"company_creation_date\\";s:10:\\"2024-05-01\\";s:8:\\"nickname\\";s:6:\\"AYIMAN\\";s:5:\\"email\\";s:36:\\"giovanni.ayimambenwe@monectyslab.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:4:\\"slug\\";s:13:\\"MR_1726051862\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:3;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:3:\\"nif\\";s:7:\\"G122353\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:12:\\"in_live_mode\\";b:0;}s:11:\\"\\u0000*\\u0000original\\";a:18:{s:2:\\"id\\";i:2;s:12:\\"company_name\\";s:6:\\"AYIMAN\\";s:21:\\"company_creation_date\\";s:10:\\"2024-05-01\\";s:8:\\"nickname\\";s:6:\\"AYIMAN\\";s:5:\\"email\\";s:36:\\"giovanni.ayimambenwe@monectyslab.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:4:\\"slug\\";s:13:\\"MR_1726051862\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:3;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:3:\\"nif\\";s:7:\\"G122353\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:12:\\"in_live_mode\\";b:0;}s:10:\\"\\u0000*\\u0000changes\\";a:0:{}s:8:\\"\\u0000*\\u0000casts\\";a:3:{s:6:\\"active\\";s:7:\\"boolean\\";s:21:\\"company_creation_date\\";s:4:\\"date\\";s:14:\\"profile_status\\";s:23:\\"App\\\\Enums\\\\ProfileStatus\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:0:{}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:0;s:9:\\"\\u0000*\\u0000hidden\\";a:0:{}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:0:{}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}}}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:1;s:9:\\"\\u0000*\\u0000hidden\\";a:2:{i:0;s:8:\\"password\\";i:1;s:14:\\"remember_token\\";}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:7:{i:0;s:9:\\"firstname\\";i:1;s:8:\\"lastname\\";i:2;s:5:\\"email\\";i:3;s:17:\\"email_verified_at\\";i:4;s:5:\\"phone\\";i:5;s:8:\\"password\\";i:6;s:6:\\"active\\";}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}s:19:\\"\\u0000*\\u0000authPasswordName\\";s:8:\\"password\\";s:20:\\"\\u0000*\\u0000rememberTokenName\\";s:14:\\"remember_token\\";s:14:\\"\\u0000*\\u0000accessToken\\";N;}}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:0;s:9:\\"\\u0000*\\u0000hidden\\";a:0:{}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:0:{}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}}s:10:\\"isRejected\\";b:0;}}s:5:\\"tries\\";i:3;s:13:\\"maxExceptions\\";N;s:7:\\"backoff\\";N;s:10:\\"retryUntil\\";N;s:7:\\"timeout\\";N;s:13:\\"failOnTimeout\\";b:0;s:17:\\"shouldBeEncrypted\\";b:0;s:3:\\"job\\";N;s:10:\\"connection\\";N;s:5:\\"queue\\";N;s:5:\\"delay\\";N;s:11:\\"afterCommit\\";N;s:10:\\"middleware\\";a:0:{}s:7:\\"chained\\";a:0:{}s:15:\\"chainConnection\\";N;s:10:\\"chainQueue\\";N;s:19:\\"chainCatchCallbacks\\";N;}"}}	0	\N	1726653885	1726653885
3	default	{"uuid":"565be0ec-be6f-4891-9622-06d37f6d5b56","displayName":"App\\\\Listeners\\\\MerchantAccountInLiveModeListener","job":"Illuminate\\\\Queue\\\\CallQueuedHandler@call","maxTries":3,"maxExceptions":null,"failOnTimeout":false,"backoff":null,"timeout":null,"retryUntil":null,"data":{"commandName":"Illuminate\\\\Events\\\\CallQueuedListener","command":"O:36:\\"Illuminate\\\\Events\\\\CallQueuedListener\\":20:{s:5:\\"class\\";s:47:\\"App\\\\Listeners\\\\MerchantAccountInLiveModeListener\\";s:6:\\"method\\";s:6:\\"handle\\";s:4:\\"data\\";a:1:{i:0;O:41:\\"App\\\\Events\\\\MerchantAccountInLiveModeEvent\\":1:{s:15:\\"merchantAccount\\";O:26:\\"App\\\\Models\\\\MerchantAccount\\":30:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:17:\\"merchant_accounts\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:0:{}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:18:{s:2:\\"id\\";i:2;s:12:\\"company_name\\";s:6:\\"AYIMAN\\";s:21:\\"company_creation_date\\";s:10:\\"2024-05-01\\";s:8:\\"nickname\\";s:6:\\"AYIMAN\\";s:5:\\"email\\";s:36:\\"giovanni.ayimambenwe@monectyslab.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:4:\\"slug\\";s:13:\\"MR_1726051862\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:3;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:19:42\\";s:3:\\"nif\\";s:7:\\"G122353\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:12:\\"in_live_mode\\";b:1;}s:11:\\"\\u0000*\\u0000original\\";a:18:{s:2:\\"id\\";i:2;s:12:\\"company_name\\";s:6:\\"AYIMAN\\";s:21:\\"company_creation_date\\";s:10:\\"2024-05-01\\";s:8:\\"nickname\\";s:6:\\"AYIMAN\\";s:5:\\"email\\";s:36:\\"giovanni.ayimambenwe@monectyslab.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:4:\\"slug\\";s:13:\\"MR_1726051862\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:3;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:19:42\\";s:3:\\"nif\\";s:7:\\"G122353\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:12:\\"in_live_mode\\";b:1;}s:10:\\"\\u0000*\\u0000changes\\";a:2:{s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:19:42\\";s:12:\\"in_live_mode\\";b:1;}s:8:\\"\\u0000*\\u0000casts\\";a:3:{s:6:\\"active\\";s:7:\\"boolean\\";s:21:\\"company_creation_date\\";s:4:\\"date\\";s:14:\\"profile_status\\";s:23:\\"App\\\\Enums\\\\ProfileStatus\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:2:{s:20:\\"testOperationAccount\\";O:27:\\"App\\\\Models\\\\OperationAccount\\":30:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:18:\\"operation_accounts\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:0:{}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:19:{s:2:\\"id\\";i:2;s:4:\\"code\\";s:17:\\"ACC_66E17616948B3\\";s:4:\\"name\\";s:11:\\"Compte TEST\\";s:7:\\"balance\\";s:4:\\"5900\\";s:6:\\"active\\";b:1;s:19:\\"merchant_account_id\\";i:2;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-11 11:51:02\\";s:9:\\"client_id\\";N;s:13:\\"client_secret\\";N;s:11:\\"environment\\";s:4:\\"TEST\\";s:10:\\"secret_key\\";s:184:\\"eyJpdiI6IlV6YmR5RnFYMExGL0xQUjciLCJ2YWx1ZSI6IndIVUFZMkJmckU0VW01cEVWY0MzLzNtaGhMVklLRStyK0xRYk1EckplK1VqREZxbDVCV2FwRXdJRm9vPSIsIm1hYyI6IiIsInRhZyI6IjBTeXJ0djdvbkdVVjY1U00xQTZVamc9PSJ9\\";s:29:\\"repatriation_threshold_amount\\";s:1:\\"0\\";s:11:\\"max_balance\\";s:8:\\"10000000\\";s:31:\\"repatriation_max_amount_per_day\\";s:7:\\"2000000\\";s:32:\\"repatriation_max_amount_per_week\\";s:7:\\"5000000\\";s:33:\\"repatriation_max_amount_per_month\\";s:8:\\"10000000\\";s:28:\\"has_automatable_repatriation\\";b:0;s:23:\\"repatriation_account_id\\";N;}s:11:\\"\\u0000*\\u0000original\\";a:19:{s:2:\\"id\\";i:2;s:4:\\"code\\";s:17:\\"ACC_66E17616948B3\\";s:4:\\"name\\";s:11:\\"Compte TEST\\";s:7:\\"balance\\";s:4:\\"5900\\";s:6:\\"active\\";b:1;s:19:\\"merchant_account_id\\";i:2;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-11 11:51:02\\";s:9:\\"client_id\\";N;s:13:\\"client_secret\\";N;s:11:\\"environment\\";s:4:\\"TEST\\";s:10:\\"secret_key\\";s:184:\\"eyJpdiI6IlV6YmR5RnFYMExGL0xQUjciLCJ2YWx1ZSI6IndIVUFZMkJmckU0VW01cEVWY0MzLzNtaGhMVklLRStyK0xRYk1EckplK1VqREZxbDVCV2FwRXdJRm9vPSIsIm1hYyI6IiIsInRhZyI6IjBTeXJ0djdvbkdVVjY1U00xQTZVamc9PSJ9\\";s:29:\\"repatriation_threshold_amount\\";s:1:\\"0\\";s:11:\\"max_balance\\";s:8:\\"10000000\\";s:31:\\"repatriation_max_amount_per_day\\";s:7:\\"2000000\\";s:32:\\"repatriation_max_amount_per_week\\";s:7:\\"5000000\\";s:33:\\"repatriation_max_amount_per_month\\";s:8:\\"10000000\\";s:28:\\"has_automatable_repatriation\\";b:0;s:23:\\"repatriation_account_id\\";N;}s:10:\\"\\u0000*\\u0000changes\\";a:0:{}s:8:\\"\\u0000*\\u0000casts\\";a:2:{s:11:\\"environment\\";s:25:\\"App\\\\Enums\\\\EnvironmentEnum\\";s:6:\\"active\\";s:7:\\"boolean\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:0:{}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:0;s:9:\\"\\u0000*\\u0000hidden\\";a:0:{}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:14:{i:0;s:4:\\"code\\";i:1;s:4:\\"name\\";i:2;s:7:\\"balance\\";i:3;s:11:\\"environment\\";i:4;s:6:\\"active\\";i:5;s:19:\\"merchant_account_id\\";i:6;s:9:\\"client_id\\";i:7;s:13:\\"client_secret\\";i:8;s:10:\\"secret_key\\";i:9;s:29:\\"repatriation_threshold_amount\\";i:10;s:11:\\"max_balance\\";i:11;s:31:\\"repatriation_max_amount_per_day\\";i:12;s:32:\\"repatriation_max_amount_per_week\\";i:13;s:33:\\"repatriation_max_amount_per_month\\";}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}}s:5:\\"owner\\";O:15:\\"App\\\\Models\\\\User\\":33:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:5:\\"users\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:1:{i:0;s:15:\\"merchantAccount\\";}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:13:{s:2:\\"id\\";i:3;s:9:\\"firstname\\";s:19:\\"Giovanni Ange Ivane\\";s:8:\\"lastname\\";s:11:\\"AYIMAMBENWE\\";s:5:\\"email\\";s:18:\\"gioayima@gmail.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:17:\\"email_verified_at\\";s:19:\\"2024-09-11 11:50:52\\";s:8:\\"password\\";s:60:\\"$2y$12$rMVhwgd2g1FGKC8e2.R7auNMKTEmmEn4G1R.cL4yVzVu\\/ask\\/EyN6\\";s:6:\\"active\\";b:1;s:14:\\"remember_token\\";N;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:50:21\\";s:10:\\"updated_at\\";s:19:\\"2024-09-11 11:51:02\\";s:4:\\"uuid\\";s:36:\\"9cfbc691-05d7-4f50-97b7-70889770d2cf\\";s:9:\\"parent_id\\";N;}s:11:\\"\\u0000*\\u0000original\\";a:13:{s:2:\\"id\\";i:3;s:9:\\"firstname\\";s:19:\\"Giovanni Ange Ivane\\";s:8:\\"lastname\\";s:11:\\"AYIMAMBENWE\\";s:5:\\"email\\";s:18:\\"gioayima@gmail.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:17:\\"email_verified_at\\";s:19:\\"2024-09-11 11:50:52\\";s:8:\\"password\\";s:60:\\"$2y$12$rMVhwgd2g1FGKC8e2.R7auNMKTEmmEn4G1R.cL4yVzVu\\/ask\\/EyN6\\";s:6:\\"active\\";b:1;s:14:\\"remember_token\\";N;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:50:21\\";s:10:\\"updated_at\\";s:19:\\"2024-09-11 11:51:02\\";s:4:\\"uuid\\";s:36:\\"9cfbc691-05d7-4f50-97b7-70889770d2cf\\";s:9:\\"parent_id\\";N;}s:10:\\"\\u0000*\\u0000changes\\";a:0:{}s:8:\\"\\u0000*\\u0000casts\\";a:2:{s:17:\\"email_verified_at\\";s:8:\\"datetime\\";s:8:\\"password\\";s:6:\\"hashed\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:1:{s:15:\\"merchantAccount\\";O:26:\\"App\\\\Models\\\\MerchantAccount\\":30:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:17:\\"merchant_accounts\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:0:{}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:18:{s:2:\\"id\\";i:2;s:12:\\"company_name\\";s:6:\\"AYIMAN\\";s:21:\\"company_creation_date\\";s:10:\\"2024-05-01\\";s:8:\\"nickname\\";s:6:\\"AYIMAN\\";s:5:\\"email\\";s:36:\\"giovanni.ayimambenwe@monectyslab.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:4:\\"slug\\";s:13:\\"MR_1726051862\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:3;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:19:42\\";s:3:\\"nif\\";s:7:\\"G122353\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:12:\\"in_live_mode\\";b:1;}s:11:\\"\\u0000*\\u0000original\\";a:18:{s:2:\\"id\\";i:2;s:12:\\"company_name\\";s:6:\\"AYIMAN\\";s:21:\\"company_creation_date\\";s:10:\\"2024-05-01\\";s:8:\\"nickname\\";s:6:\\"AYIMAN\\";s:5:\\"email\\";s:36:\\"giovanni.ayimambenwe@monectyslab.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:4:\\"slug\\";s:13:\\"MR_1726051862\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:3;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:19:42\\";s:3:\\"nif\\";s:7:\\"G122353\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:12:\\"in_live_mode\\";b:1;}s:10:\\"\\u0000*\\u0000changes\\";a:0:{}s:8:\\"\\u0000*\\u0000casts\\";a:3:{s:6:\\"active\\";s:7:\\"boolean\\";s:21:\\"company_creation_date\\";s:4:\\"date\\";s:14:\\"profile_status\\";s:23:\\"App\\\\Enums\\\\ProfileStatus\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:0:{}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:0;s:9:\\"\\u0000*\\u0000hidden\\";a:0:{}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:0:{}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}}}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:1;s:9:\\"\\u0000*\\u0000hidden\\";a:2:{i:0;s:8:\\"password\\";i:1;s:14:\\"remember_token\\";}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:7:{i:0;s:9:\\"firstname\\";i:1;s:8:\\"lastname\\";i:2;s:5:\\"email\\";i:3;s:17:\\"email_verified_at\\";i:4;s:5:\\"phone\\";i:5;s:8:\\"password\\";i:6;s:6:\\"active\\";}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}s:19:\\"\\u0000*\\u0000authPasswordName\\";s:8:\\"password\\";s:20:\\"\\u0000*\\u0000rememberTokenName\\";s:14:\\"remember_token\\";s:14:\\"\\u0000*\\u0000accessToken\\";N;}}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:0;s:9:\\"\\u0000*\\u0000hidden\\";a:0:{}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:0:{}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}}}}s:5:\\"tries\\";i:3;s:13:\\"maxExceptions\\";N;s:7:\\"backoff\\";N;s:10:\\"retryUntil\\";N;s:7:\\"timeout\\";N;s:13:\\"failOnTimeout\\";b:0;s:17:\\"shouldBeEncrypted\\";b:0;s:3:\\"job\\";N;s:10:\\"connection\\";N;s:5:\\"queue\\";N;s:5:\\"delay\\";N;s:11:\\"afterCommit\\";N;s:10:\\"middleware\\";a:0:{}s:7:\\"chained\\";a:0:{}s:15:\\"chainConnection\\";N;s:10:\\"chainQueue\\";N;s:19:\\"chainCatchCallbacks\\";N;}"}}	0	\N	1726654782	1726654782
4	default	{"uuid":"3d571a67-250d-498f-abad-3d99269e690c","displayName":"App\\\\Listeners\\\\MerchantAccountInLiveModeListener","job":"Illuminate\\\\Queue\\\\CallQueuedHandler@call","maxTries":3,"maxExceptions":null,"failOnTimeout":false,"backoff":null,"timeout":null,"retryUntil":null,"data":{"commandName":"Illuminate\\\\Events\\\\CallQueuedListener","command":"O:36:\\"Illuminate\\\\Events\\\\CallQueuedListener\\":20:{s:5:\\"class\\";s:47:\\"App\\\\Listeners\\\\MerchantAccountInLiveModeListener\\";s:6:\\"method\\";s:6:\\"handle\\";s:4:\\"data\\";a:1:{i:0;O:41:\\"App\\\\Events\\\\MerchantAccountInLiveModeEvent\\":1:{s:15:\\"merchantAccount\\";O:26:\\"App\\\\Models\\\\MerchantAccount\\":30:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:17:\\"merchant_accounts\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:0:{}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:18:{s:2:\\"id\\";i:2;s:12:\\"company_name\\";s:6:\\"AYIMAN\\";s:21:\\"company_creation_date\\";s:10:\\"2024-05-01\\";s:8:\\"nickname\\";s:6:\\"AYIMAN\\";s:5:\\"email\\";s:36:\\"giovanni.ayimambenwe@monectyslab.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:4:\\"slug\\";s:13:\\"MR_1726051862\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:3;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:27:32\\";s:3:\\"nif\\";s:7:\\"G122353\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:12:\\"in_live_mode\\";b:1;}s:11:\\"\\u0000*\\u0000original\\";a:18:{s:2:\\"id\\";i:2;s:12:\\"company_name\\";s:6:\\"AYIMAN\\";s:21:\\"company_creation_date\\";s:10:\\"2024-05-01\\";s:8:\\"nickname\\";s:6:\\"AYIMAN\\";s:5:\\"email\\";s:36:\\"giovanni.ayimambenwe@monectyslab.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:4:\\"slug\\";s:13:\\"MR_1726051862\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:3;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:27:32\\";s:3:\\"nif\\";s:7:\\"G122353\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:12:\\"in_live_mode\\";b:1;}s:10:\\"\\u0000*\\u0000changes\\";a:2:{s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:27:32\\";s:12:\\"in_live_mode\\";b:1;}s:8:\\"\\u0000*\\u0000casts\\";a:3:{s:6:\\"active\\";s:7:\\"boolean\\";s:21:\\"company_creation_date\\";s:4:\\"date\\";s:14:\\"profile_status\\";s:23:\\"App\\\\Enums\\\\ProfileStatus\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:2:{s:20:\\"testOperationAccount\\";O:27:\\"App\\\\Models\\\\OperationAccount\\":30:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:18:\\"operation_accounts\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:0:{}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:19:{s:2:\\"id\\";i:2;s:4:\\"code\\";s:17:\\"ACC_66E17616948B3\\";s:4:\\"name\\";s:11:\\"Compte TEST\\";s:7:\\"balance\\";s:4:\\"5900\\";s:6:\\"active\\";b:1;s:19:\\"merchant_account_id\\";i:2;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-11 11:51:02\\";s:9:\\"client_id\\";N;s:13:\\"client_secret\\";N;s:11:\\"environment\\";s:4:\\"TEST\\";s:10:\\"secret_key\\";s:184:\\"eyJpdiI6IlV6YmR5RnFYMExGL0xQUjciLCJ2YWx1ZSI6IndIVUFZMkJmckU0VW01cEVWY0MzLzNtaGhMVklLRStyK0xRYk1EckplK1VqREZxbDVCV2FwRXdJRm9vPSIsIm1hYyI6IiIsInRhZyI6IjBTeXJ0djdvbkdVVjY1U00xQTZVamc9PSJ9\\";s:29:\\"repatriation_threshold_amount\\";s:1:\\"0\\";s:11:\\"max_balance\\";s:8:\\"10000000\\";s:31:\\"repatriation_max_amount_per_day\\";s:7:\\"2000000\\";s:32:\\"repatriation_max_amount_per_week\\";s:7:\\"5000000\\";s:33:\\"repatriation_max_amount_per_month\\";s:8:\\"10000000\\";s:28:\\"has_automatable_repatriation\\";b:0;s:23:\\"repatriation_account_id\\";N;}s:11:\\"\\u0000*\\u0000original\\";a:19:{s:2:\\"id\\";i:2;s:4:\\"code\\";s:17:\\"ACC_66E17616948B3\\";s:4:\\"name\\";s:11:\\"Compte TEST\\";s:7:\\"balance\\";s:4:\\"5900\\";s:6:\\"active\\";b:1;s:19:\\"merchant_account_id\\";i:2;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-11 11:51:02\\";s:9:\\"client_id\\";N;s:13:\\"client_secret\\";N;s:11:\\"environment\\";s:4:\\"TEST\\";s:10:\\"secret_key\\";s:184:\\"eyJpdiI6IlV6YmR5RnFYMExGL0xQUjciLCJ2YWx1ZSI6IndIVUFZMkJmckU0VW01cEVWY0MzLzNtaGhMVklLRStyK0xRYk1EckplK1VqREZxbDVCV2FwRXdJRm9vPSIsIm1hYyI6IiIsInRhZyI6IjBTeXJ0djdvbkdVVjY1U00xQTZVamc9PSJ9\\";s:29:\\"repatriation_threshold_amount\\";s:1:\\"0\\";s:11:\\"max_balance\\";s:8:\\"10000000\\";s:31:\\"repatriation_max_amount_per_day\\";s:7:\\"2000000\\";s:32:\\"repatriation_max_amount_per_week\\";s:7:\\"5000000\\";s:33:\\"repatriation_max_amount_per_month\\";s:8:\\"10000000\\";s:28:\\"has_automatable_repatriation\\";b:0;s:23:\\"repatriation_account_id\\";N;}s:10:\\"\\u0000*\\u0000changes\\";a:0:{}s:8:\\"\\u0000*\\u0000casts\\";a:2:{s:11:\\"environment\\";s:25:\\"App\\\\Enums\\\\EnvironmentEnum\\";s:6:\\"active\\";s:7:\\"boolean\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:0:{}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:0;s:9:\\"\\u0000*\\u0000hidden\\";a:0:{}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:14:{i:0;s:4:\\"code\\";i:1;s:4:\\"name\\";i:2;s:7:\\"balance\\";i:3;s:11:\\"environment\\";i:4;s:6:\\"active\\";i:5;s:19:\\"merchant_account_id\\";i:6;s:9:\\"client_id\\";i:7;s:13:\\"client_secret\\";i:8;s:10:\\"secret_key\\";i:9;s:29:\\"repatriation_threshold_amount\\";i:10;s:11:\\"max_balance\\";i:11;s:31:\\"repatriation_max_amount_per_day\\";i:12;s:32:\\"repatriation_max_amount_per_week\\";i:13;s:33:\\"repatriation_max_amount_per_month\\";}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}}s:5:\\"owner\\";O:15:\\"App\\\\Models\\\\User\\":33:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:5:\\"users\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:1:{i:0;s:15:\\"merchantAccount\\";}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:13:{s:2:\\"id\\";i:3;s:9:\\"firstname\\";s:19:\\"Giovanni Ange Ivane\\";s:8:\\"lastname\\";s:11:\\"AYIMAMBENWE\\";s:5:\\"email\\";s:18:\\"gioayima@gmail.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:17:\\"email_verified_at\\";s:19:\\"2024-09-11 11:50:52\\";s:8:\\"password\\";s:60:\\"$2y$12$rMVhwgd2g1FGKC8e2.R7auNMKTEmmEn4G1R.cL4yVzVu\\/ask\\/EyN6\\";s:6:\\"active\\";b:1;s:14:\\"remember_token\\";N;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:50:21\\";s:10:\\"updated_at\\";s:19:\\"2024-09-11 11:51:02\\";s:4:\\"uuid\\";s:36:\\"9cfbc691-05d7-4f50-97b7-70889770d2cf\\";s:9:\\"parent_id\\";N;}s:11:\\"\\u0000*\\u0000original\\";a:13:{s:2:\\"id\\";i:3;s:9:\\"firstname\\";s:19:\\"Giovanni Ange Ivane\\";s:8:\\"lastname\\";s:11:\\"AYIMAMBENWE\\";s:5:\\"email\\";s:18:\\"gioayima@gmail.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:17:\\"email_verified_at\\";s:19:\\"2024-09-11 11:50:52\\";s:8:\\"password\\";s:60:\\"$2y$12$rMVhwgd2g1FGKC8e2.R7auNMKTEmmEn4G1R.cL4yVzVu\\/ask\\/EyN6\\";s:6:\\"active\\";b:1;s:14:\\"remember_token\\";N;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:50:21\\";s:10:\\"updated_at\\";s:19:\\"2024-09-11 11:51:02\\";s:4:\\"uuid\\";s:36:\\"9cfbc691-05d7-4f50-97b7-70889770d2cf\\";s:9:\\"parent_id\\";N;}s:10:\\"\\u0000*\\u0000changes\\";a:0:{}s:8:\\"\\u0000*\\u0000casts\\";a:2:{s:17:\\"email_verified_at\\";s:8:\\"datetime\\";s:8:\\"password\\";s:6:\\"hashed\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:1:{s:15:\\"merchantAccount\\";O:26:\\"App\\\\Models\\\\MerchantAccount\\":30:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:17:\\"merchant_accounts\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:0:{}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:18:{s:2:\\"id\\";i:2;s:12:\\"company_name\\";s:6:\\"AYIMAN\\";s:21:\\"company_creation_date\\";s:10:\\"2024-05-01\\";s:8:\\"nickname\\";s:6:\\"AYIMAN\\";s:5:\\"email\\";s:36:\\"giovanni.ayimambenwe@monectyslab.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:4:\\"slug\\";s:13:\\"MR_1726051862\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:3;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:27:32\\";s:3:\\"nif\\";s:7:\\"G122353\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:12:\\"in_live_mode\\";b:1;}s:11:\\"\\u0000*\\u0000original\\";a:18:{s:2:\\"id\\";i:2;s:12:\\"company_name\\";s:6:\\"AYIMAN\\";s:21:\\"company_creation_date\\";s:10:\\"2024-05-01\\";s:8:\\"nickname\\";s:6:\\"AYIMAN\\";s:5:\\"email\\";s:36:\\"giovanni.ayimambenwe@monectyslab.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:4:\\"slug\\";s:13:\\"MR_1726051862\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:3;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:27:32\\";s:3:\\"nif\\";s:7:\\"G122353\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:12:\\"in_live_mode\\";b:1;}s:10:\\"\\u0000*\\u0000changes\\";a:0:{}s:8:\\"\\u0000*\\u0000casts\\";a:3:{s:6:\\"active\\";s:7:\\"boolean\\";s:21:\\"company_creation_date\\";s:4:\\"date\\";s:14:\\"profile_status\\";s:23:\\"App\\\\Enums\\\\ProfileStatus\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:0:{}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:0;s:9:\\"\\u0000*\\u0000hidden\\";a:0:{}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:0:{}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}}}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:1;s:9:\\"\\u0000*\\u0000hidden\\";a:2:{i:0;s:8:\\"password\\";i:1;s:14:\\"remember_token\\";}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:7:{i:0;s:9:\\"firstname\\";i:1;s:8:\\"lastname\\";i:2;s:5:\\"email\\";i:3;s:17:\\"email_verified_at\\";i:4;s:5:\\"phone\\";i:5;s:8:\\"password\\";i:6;s:6:\\"active\\";}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}s:19:\\"\\u0000*\\u0000authPasswordName\\";s:8:\\"password\\";s:20:\\"\\u0000*\\u0000rememberTokenName\\";s:14:\\"remember_token\\";s:14:\\"\\u0000*\\u0000accessToken\\";N;}}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:0;s:9:\\"\\u0000*\\u0000hidden\\";a:0:{}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:0:{}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}}}}s:5:\\"tries\\";i:3;s:13:\\"maxExceptions\\";N;s:7:\\"backoff\\";N;s:10:\\"retryUntil\\";N;s:7:\\"timeout\\";N;s:13:\\"failOnTimeout\\";b:0;s:17:\\"shouldBeEncrypted\\";b:0;s:3:\\"job\\";N;s:10:\\"connection\\";N;s:5:\\"queue\\";N;s:5:\\"delay\\";N;s:11:\\"afterCommit\\";N;s:10:\\"middleware\\";a:0:{}s:7:\\"chained\\";a:0:{}s:15:\\"chainConnection\\";N;s:10:\\"chainQueue\\";N;s:19:\\"chainCatchCallbacks\\";N;}"}}	0	\N	1726655252	1726655252
5	default	{"uuid":"74e2acef-8a87-4293-a008-6cc1e189e28e","displayName":"App\\\\Listeners\\\\MerchantAccountInLiveModeListener","job":"Illuminate\\\\Queue\\\\CallQueuedHandler@call","maxTries":3,"maxExceptions":null,"failOnTimeout":false,"backoff":null,"timeout":null,"retryUntil":null,"data":{"commandName":"Illuminate\\\\Events\\\\CallQueuedListener","command":"O:36:\\"Illuminate\\\\Events\\\\CallQueuedListener\\":20:{s:5:\\"class\\";s:47:\\"App\\\\Listeners\\\\MerchantAccountInLiveModeListener\\";s:6:\\"method\\";s:6:\\"handle\\";s:4:\\"data\\";a:1:{i:0;O:41:\\"App\\\\Events\\\\MerchantAccountInLiveModeEvent\\":1:{s:15:\\"merchantAccount\\";O:26:\\"App\\\\Models\\\\MerchantAccount\\":30:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:17:\\"merchant_accounts\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:0:{}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:18:{s:2:\\"id\\";i:2;s:12:\\"company_name\\";s:6:\\"AYIMAN\\";s:21:\\"company_creation_date\\";s:10:\\"2024-05-01\\";s:8:\\"nickname\\";s:6:\\"AYIMAN\\";s:5:\\"email\\";s:36:\\"giovanni.ayimambenwe@monectyslab.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:4:\\"slug\\";s:13:\\"MR_1726051862\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:3;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:46:13\\";s:3:\\"nif\\";s:7:\\"G122353\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:12:\\"in_live_mode\\";b:1;}s:11:\\"\\u0000*\\u0000original\\";a:18:{s:2:\\"id\\";i:2;s:12:\\"company_name\\";s:6:\\"AYIMAN\\";s:21:\\"company_creation_date\\";s:10:\\"2024-05-01\\";s:8:\\"nickname\\";s:6:\\"AYIMAN\\";s:5:\\"email\\";s:36:\\"giovanni.ayimambenwe@monectyslab.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:4:\\"slug\\";s:13:\\"MR_1726051862\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:3;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:46:13\\";s:3:\\"nif\\";s:7:\\"G122353\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:12:\\"in_live_mode\\";b:1;}s:10:\\"\\u0000*\\u0000changes\\";a:2:{s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:46:13\\";s:12:\\"in_live_mode\\";b:1;}s:8:\\"\\u0000*\\u0000casts\\";a:3:{s:6:\\"active\\";s:7:\\"boolean\\";s:21:\\"company_creation_date\\";s:4:\\"date\\";s:14:\\"profile_status\\";s:23:\\"App\\\\Enums\\\\ProfileStatus\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:2:{s:20:\\"testOperationAccount\\";O:27:\\"App\\\\Models\\\\OperationAccount\\":30:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:18:\\"operation_accounts\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:0:{}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:19:{s:2:\\"id\\";i:2;s:4:\\"code\\";s:17:\\"ACC_66E17616948B3\\";s:4:\\"name\\";s:11:\\"Compte TEST\\";s:7:\\"balance\\";s:4:\\"5900\\";s:6:\\"active\\";b:1;s:19:\\"merchant_account_id\\";i:2;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-11 11:51:02\\";s:9:\\"client_id\\";N;s:13:\\"client_secret\\";N;s:11:\\"environment\\";s:4:\\"TEST\\";s:10:\\"secret_key\\";s:184:\\"eyJpdiI6IlV6YmR5RnFYMExGL0xQUjciLCJ2YWx1ZSI6IndIVUFZMkJmckU0VW01cEVWY0MzLzNtaGhMVklLRStyK0xRYk1EckplK1VqREZxbDVCV2FwRXdJRm9vPSIsIm1hYyI6IiIsInRhZyI6IjBTeXJ0djdvbkdVVjY1U00xQTZVamc9PSJ9\\";s:29:\\"repatriation_threshold_amount\\";s:1:\\"0\\";s:11:\\"max_balance\\";s:8:\\"10000000\\";s:31:\\"repatriation_max_amount_per_day\\";s:7:\\"2000000\\";s:32:\\"repatriation_max_amount_per_week\\";s:7:\\"5000000\\";s:33:\\"repatriation_max_amount_per_month\\";s:8:\\"10000000\\";s:28:\\"has_automatable_repatriation\\";b:0;s:23:\\"repatriation_account_id\\";N;}s:11:\\"\\u0000*\\u0000original\\";a:19:{s:2:\\"id\\";i:2;s:4:\\"code\\";s:17:\\"ACC_66E17616948B3\\";s:4:\\"name\\";s:11:\\"Compte TEST\\";s:7:\\"balance\\";s:4:\\"5900\\";s:6:\\"active\\";b:1;s:19:\\"merchant_account_id\\";i:2;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-11 11:51:02\\";s:9:\\"client_id\\";N;s:13:\\"client_secret\\";N;s:11:\\"environment\\";s:4:\\"TEST\\";s:10:\\"secret_key\\";s:184:\\"eyJpdiI6IlV6YmR5RnFYMExGL0xQUjciLCJ2YWx1ZSI6IndIVUFZMkJmckU0VW01cEVWY0MzLzNtaGhMVklLRStyK0xRYk1EckplK1VqREZxbDVCV2FwRXdJRm9vPSIsIm1hYyI6IiIsInRhZyI6IjBTeXJ0djdvbkdVVjY1U00xQTZVamc9PSJ9\\";s:29:\\"repatriation_threshold_amount\\";s:1:\\"0\\";s:11:\\"max_balance\\";s:8:\\"10000000\\";s:31:\\"repatriation_max_amount_per_day\\";s:7:\\"2000000\\";s:32:\\"repatriation_max_amount_per_week\\";s:7:\\"5000000\\";s:33:\\"repatriation_max_amount_per_month\\";s:8:\\"10000000\\";s:28:\\"has_automatable_repatriation\\";b:0;s:23:\\"repatriation_account_id\\";N;}s:10:\\"\\u0000*\\u0000changes\\";a:0:{}s:8:\\"\\u0000*\\u0000casts\\";a:2:{s:11:\\"environment\\";s:25:\\"App\\\\Enums\\\\EnvironmentEnum\\";s:6:\\"active\\";s:7:\\"boolean\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:0:{}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:0;s:9:\\"\\u0000*\\u0000hidden\\";a:0:{}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:14:{i:0;s:4:\\"code\\";i:1;s:4:\\"name\\";i:2;s:7:\\"balance\\";i:3;s:11:\\"environment\\";i:4;s:6:\\"active\\";i:5;s:19:\\"merchant_account_id\\";i:6;s:9:\\"client_id\\";i:7;s:13:\\"client_secret\\";i:8;s:10:\\"secret_key\\";i:9;s:29:\\"repatriation_threshold_amount\\";i:10;s:11:\\"max_balance\\";i:11;s:31:\\"repatriation_max_amount_per_day\\";i:12;s:32:\\"repatriation_max_amount_per_week\\";i:13;s:33:\\"repatriation_max_amount_per_month\\";}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}}s:5:\\"owner\\";O:15:\\"App\\\\Models\\\\User\\":33:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:5:\\"users\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:1:{i:0;s:15:\\"merchantAccount\\";}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:13:{s:2:\\"id\\";i:3;s:9:\\"firstname\\";s:19:\\"Giovanni Ange Ivane\\";s:8:\\"lastname\\";s:11:\\"AYIMAMBENWE\\";s:5:\\"email\\";s:18:\\"gioayima@gmail.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:17:\\"email_verified_at\\";s:19:\\"2024-09-11 11:50:52\\";s:8:\\"password\\";s:60:\\"$2y$12$rMVhwgd2g1FGKC8e2.R7auNMKTEmmEn4G1R.cL4yVzVu\\/ask\\/EyN6\\";s:6:\\"active\\";b:1;s:14:\\"remember_token\\";N;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:50:21\\";s:10:\\"updated_at\\";s:19:\\"2024-09-11 11:51:02\\";s:4:\\"uuid\\";s:36:\\"9cfbc691-05d7-4f50-97b7-70889770d2cf\\";s:9:\\"parent_id\\";N;}s:11:\\"\\u0000*\\u0000original\\";a:13:{s:2:\\"id\\";i:3;s:9:\\"firstname\\";s:19:\\"Giovanni Ange Ivane\\";s:8:\\"lastname\\";s:11:\\"AYIMAMBENWE\\";s:5:\\"email\\";s:18:\\"gioayima@gmail.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:17:\\"email_verified_at\\";s:19:\\"2024-09-11 11:50:52\\";s:8:\\"password\\";s:60:\\"$2y$12$rMVhwgd2g1FGKC8e2.R7auNMKTEmmEn4G1R.cL4yVzVu\\/ask\\/EyN6\\";s:6:\\"active\\";b:1;s:14:\\"remember_token\\";N;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:50:21\\";s:10:\\"updated_at\\";s:19:\\"2024-09-11 11:51:02\\";s:4:\\"uuid\\";s:36:\\"9cfbc691-05d7-4f50-97b7-70889770d2cf\\";s:9:\\"parent_id\\";N;}s:10:\\"\\u0000*\\u0000changes\\";a:0:{}s:8:\\"\\u0000*\\u0000casts\\";a:2:{s:17:\\"email_verified_at\\";s:8:\\"datetime\\";s:8:\\"password\\";s:6:\\"hashed\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:1:{s:15:\\"merchantAccount\\";O:26:\\"App\\\\Models\\\\MerchantAccount\\":30:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:17:\\"merchant_accounts\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:0:{}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:18:{s:2:\\"id\\";i:2;s:12:\\"company_name\\";s:6:\\"AYIMAN\\";s:21:\\"company_creation_date\\";s:10:\\"2024-05-01\\";s:8:\\"nickname\\";s:6:\\"AYIMAN\\";s:5:\\"email\\";s:36:\\"giovanni.ayimambenwe@monectyslab.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:4:\\"slug\\";s:13:\\"MR_1726051862\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:3;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:46:13\\";s:3:\\"nif\\";s:7:\\"G122353\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:12:\\"in_live_mode\\";b:1;}s:11:\\"\\u0000*\\u0000original\\";a:18:{s:2:\\"id\\";i:2;s:12:\\"company_name\\";s:6:\\"AYIMAN\\";s:21:\\"company_creation_date\\";s:10:\\"2024-05-01\\";s:8:\\"nickname\\";s:6:\\"AYIMAN\\";s:5:\\"email\\";s:36:\\"giovanni.ayimambenwe@monectyslab.com\\";s:5:\\"phone\\";s:9:\\"074416546\\";s:4:\\"slug\\";s:13:\\"MR_1726051862\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:3;s:10:\\"created_at\\";s:19:\\"2024-09-11 11:51:02\\";s:10:\\"updated_at\\";s:19:\\"2024-09-18 11:46:13\\";s:3:\\"nif\\";s:7:\\"G122353\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";s:19:\\"2024-09-18 11:04:45\\";s:12:\\"in_live_mode\\";b:1;}s:10:\\"\\u0000*\\u0000changes\\";a:0:{}s:8:\\"\\u0000*\\u0000casts\\";a:3:{s:6:\\"active\\";s:7:\\"boolean\\";s:21:\\"company_creation_date\\";s:4:\\"date\\";s:14:\\"profile_status\\";s:23:\\"App\\\\Enums\\\\ProfileStatus\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:0:{}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:0;s:9:\\"\\u0000*\\u0000hidden\\";a:0:{}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:0:{}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}}}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:1;s:9:\\"\\u0000*\\u0000hidden\\";a:2:{i:0;s:8:\\"password\\";i:1;s:14:\\"remember_token\\";}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:7:{i:0;s:9:\\"firstname\\";i:1;s:8:\\"lastname\\";i:2;s:5:\\"email\\";i:3;s:17:\\"email_verified_at\\";i:4;s:5:\\"phone\\";i:5;s:8:\\"password\\";i:6;s:6:\\"active\\";}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}s:19:\\"\\u0000*\\u0000authPasswordName\\";s:8:\\"password\\";s:20:\\"\\u0000*\\u0000rememberTokenName\\";s:14:\\"remember_token\\";s:14:\\"\\u0000*\\u0000accessToken\\";N;}}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:0;s:9:\\"\\u0000*\\u0000hidden\\";a:0:{}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:0:{}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}}}}s:5:\\"tries\\";i:3;s:13:\\"maxExceptions\\";N;s:7:\\"backoff\\";N;s:10:\\"retryUntil\\";N;s:7:\\"timeout\\";N;s:13:\\"failOnTimeout\\";b:0;s:17:\\"shouldBeEncrypted\\";b:0;s:3:\\"job\\";N;s:10:\\"connection\\";N;s:5:\\"queue\\";N;s:5:\\"delay\\";N;s:11:\\"afterCommit\\";N;s:10:\\"middleware\\";a:0:{}s:7:\\"chained\\";a:0:{}s:15:\\"chainConnection\\";N;s:10:\\"chainQueue\\";N;s:19:\\"chainCatchCallbacks\\";N;}"}}	0	\N	1726656373	1726656373
6	default	{"uuid":"000c39a3-207b-4987-b66e-cbc48ccf7040","displayName":"App\\\\Listeners\\\\ProfileValidationListener","job":"Illuminate\\\\Queue\\\\CallQueuedHandler@call","maxTries":3,"maxExceptions":null,"failOnTimeout":false,"backoff":null,"timeout":null,"retryUntil":null,"data":{"commandName":"Illuminate\\\\Events\\\\CallQueuedListener","command":"O:36:\\"Illuminate\\\\Events\\\\CallQueuedListener\\":20:{s:5:\\"class\\";s:39:\\"App\\\\Listeners\\\\ProfileValidationListener\\";s:6:\\"method\\";s:6:\\"handle\\";s:4:\\"data\\";a:1:{i:0;O:32:\\"App\\\\Events\\\\ProfileValidatedEvent\\":2:{s:15:\\"merchantAccount\\";O:26:\\"App\\\\Models\\\\MerchantAccount\\":30:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:17:\\"merchant_accounts\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:0:{}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:18:{s:2:\\"id\\";i:3;s:12:\\"company_name\\";s:3:\\"GOH\\";s:21:\\"company_creation_date\\";s:10:\\"2024-09-08\\";s:8:\\"nickname\\";s:3:\\"POH\\";s:5:\\"email\\";s:13:\\"gedeob@sde.cf\\";s:5:\\"phone\\";s:9:\\"075772768\\";s:4:\\"slug\\";s:13:\\"MR_1726063868\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:4;s:10:\\"created_at\\";s:19:\\"2024-09-11 15:11:08\\";s:10:\\"updated_at\\";s:19:\\"2024-09-26 13:04:07\\";s:3:\\"nif\\";s:3:\\"sgd\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";O:25:\\"Illuminate\\\\Support\\\\Carbon\\":4:{s:4:\\"date\\";s:26:\\"2024-09-26 13:04:07.636902\\";s:13:\\"timezone_type\\";i:3;s:8:\\"timezone\\";s:17:\\"Africa\\/Libreville\\";s:18:\\"dumpDateProperties\\";a:2:{s:4:\\"date\\";s:26:\\"2024-09-26 13:04:07.636902\\";s:8:\\"timezone\\";s:17:\\"Africa\\/Libreville\\";}}s:12:\\"in_live_mode\\";b:0;}s:11:\\"\\u0000*\\u0000original\\";a:18:{s:2:\\"id\\";i:3;s:12:\\"company_name\\";s:3:\\"GOH\\";s:21:\\"company_creation_date\\";s:10:\\"2024-09-08\\";s:8:\\"nickname\\";s:3:\\"POH\\";s:5:\\"email\\";s:13:\\"gedeob@sde.cf\\";s:5:\\"phone\\";s:9:\\"075772768\\";s:4:\\"slug\\";s:13:\\"MR_1726063868\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:4;s:10:\\"created_at\\";s:19:\\"2024-09-11 15:11:08\\";s:10:\\"updated_at\\";s:19:\\"2024-09-26 13:04:07\\";s:3:\\"nif\\";s:3:\\"sgd\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";r:36;s:12:\\"in_live_mode\\";b:0;}s:10:\\"\\u0000*\\u0000changes\\";a:3:{s:10:\\"updated_at\\";s:19:\\"2024-09-26 13:04:07\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";r:36;}s:8:\\"\\u0000*\\u0000casts\\";a:3:{s:6:\\"active\\";s:7:\\"boolean\\";s:21:\\"company_creation_date\\";s:4:\\"date\\";s:14:\\"profile_status\\";s:23:\\"App\\\\Enums\\\\ProfileStatus\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:1:{s:5:\\"owner\\";O:15:\\"App\\\\Models\\\\User\\":33:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:5:\\"users\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:1:{i:0;s:15:\\"merchantAccount\\";}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:13:{s:2:\\"id\\";i:4;s:9:\\"firstname\\";s:1:\\"g\\";s:8:\\"lastname\\";s:4:\\"gede\\";s:5:\\"email\\";s:19:\\"gedeongoh@gmail.com\\";s:5:\\"phone\\";s:9:\\"075772768\\";s:17:\\"email_verified_at\\";s:19:\\"2024-09-11 15:10:53\\";s:8:\\"password\\";s:60:\\"$2y$12$wb5RouVf1sq3erVjXbgNeepv1v972a76GzQtUywkGzYoraS9.PNVC\\";s:6:\\"active\\";b:1;s:14:\\"remember_token\\";N;s:10:\\"created_at\\";s:19:\\"2024-09-11 15:10:17\\";s:10:\\"updated_at\\";s:19:\\"2024-09-11 15:11:08\\";s:4:\\"uuid\\";s:36:\\"9cfc0e11-8cd1-4845-a596-9e22299d7d80\\";s:9:\\"parent_id\\";N;}s:11:\\"\\u0000*\\u0000original\\";a:13:{s:2:\\"id\\";i:4;s:9:\\"firstname\\";s:1:\\"g\\";s:8:\\"lastname\\";s:4:\\"gede\\";s:5:\\"email\\";s:19:\\"gedeongoh@gmail.com\\";s:5:\\"phone\\";s:9:\\"075772768\\";s:17:\\"email_verified_at\\";s:19:\\"2024-09-11 15:10:53\\";s:8:\\"password\\";s:60:\\"$2y$12$wb5RouVf1sq3erVjXbgNeepv1v972a76GzQtUywkGzYoraS9.PNVC\\";s:6:\\"active\\";b:1;s:14:\\"remember_token\\";N;s:10:\\"created_at\\";s:19:\\"2024-09-11 15:10:17\\";s:10:\\"updated_at\\";s:19:\\"2024-09-11 15:11:08\\";s:4:\\"uuid\\";s:36:\\"9cfc0e11-8cd1-4845-a596-9e22299d7d80\\";s:9:\\"parent_id\\";N;}s:10:\\"\\u0000*\\u0000changes\\";a:0:{}s:8:\\"\\u0000*\\u0000casts\\";a:2:{s:17:\\"email_verified_at\\";s:8:\\"datetime\\";s:8:\\"password\\";s:6:\\"hashed\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:1:{s:15:\\"merchantAccount\\";O:26:\\"App\\\\Models\\\\MerchantAccount\\":30:{s:13:\\"\\u0000*\\u0000connection\\";s:5:\\"pgsql\\";s:8:\\"\\u0000*\\u0000table\\";s:17:\\"merchant_accounts\\";s:13:\\"\\u0000*\\u0000primaryKey\\";s:2:\\"id\\";s:10:\\"\\u0000*\\u0000keyType\\";s:3:\\"int\\";s:12:\\"incrementing\\";b:1;s:7:\\"\\u0000*\\u0000with\\";a:0:{}s:12:\\"\\u0000*\\u0000withCount\\";a:0:{}s:19:\\"preventsLazyLoading\\";b:0;s:10:\\"\\u0000*\\u0000perPage\\";i:15;s:6:\\"exists\\";b:1;s:18:\\"wasRecentlyCreated\\";b:0;s:28:\\"\\u0000*\\u0000escapeWhenCastingToString\\";b:0;s:13:\\"\\u0000*\\u0000attributes\\";a:18:{s:2:\\"id\\";i:3;s:12:\\"company_name\\";s:3:\\"GOH\\";s:21:\\"company_creation_date\\";s:10:\\"2024-09-08\\";s:8:\\"nickname\\";s:3:\\"POH\\";s:5:\\"email\\";s:13:\\"gedeob@sde.cf\\";s:5:\\"phone\\";s:9:\\"075772768\\";s:4:\\"slug\\";s:13:\\"MR_1726063868\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:4;s:10:\\"created_at\\";s:19:\\"2024-09-11 15:11:08\\";s:10:\\"updated_at\\";s:19:\\"2024-09-26 13:04:07\\";s:3:\\"nif\\";s:3:\\"sgd\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";s:19:\\"2024-09-26 13:04:07\\";s:12:\\"in_live_mode\\";b:0;}s:11:\\"\\u0000*\\u0000original\\";a:18:{s:2:\\"id\\";i:3;s:12:\\"company_name\\";s:3:\\"GOH\\";s:21:\\"company_creation_date\\";s:10:\\"2024-09-08\\";s:8:\\"nickname\\";s:3:\\"POH\\";s:5:\\"email\\";s:13:\\"gedeob@sde.cf\\";s:5:\\"phone\\";s:9:\\"075772768\\";s:4:\\"slug\\";s:13:\\"MR_1726063868\\";s:7:\\"website\\";N;s:6:\\"active\\";b:1;s:18:\\"industry_sector_id\\";i:2;s:7:\\"city_id\\";i:2;s:8:\\"owner_id\\";i:4;s:10:\\"created_at\\";s:19:\\"2024-09-11 15:11:08\\";s:10:\\"updated_at\\";s:19:\\"2024-09-26 13:04:07\\";s:3:\\"nif\\";s:3:\\"sgd\\";s:14:\\"profile_status\\";s:9:\\"validated\\";s:20:\\"profile_validated_at\\";s:19:\\"2024-09-26 13:04:07\\";s:12:\\"in_live_mode\\";b:0;}s:10:\\"\\u0000*\\u0000changes\\";a:0:{}s:8:\\"\\u0000*\\u0000casts\\";a:3:{s:6:\\"active\\";s:7:\\"boolean\\";s:21:\\"company_creation_date\\";s:4:\\"date\\";s:14:\\"profile_status\\";s:23:\\"App\\\\Enums\\\\ProfileStatus\\";}s:17:\\"\\u0000*\\u0000classCastCache\\";a:0:{}s:21:\\"\\u0000*\\u0000attributeCastCache\\";a:0:{}s:13:\\"\\u0000*\\u0000dateFormat\\";N;s:10:\\"\\u0000*\\u0000appends\\";a:0:{}s:19:\\"\\u0000*\\u0000dispatchesEvents\\";a:0:{}s:14:\\"\\u0000*\\u0000observables\\";a:0:{}s:12:\\"\\u0000*\\u0000relations\\";a:0:{}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:0;s:9:\\"\\u0000*\\u0000hidden\\";a:0:{}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:0:{}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}}}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:1;s:9:\\"\\u0000*\\u0000hidden\\";a:2:{i:0;s:8:\\"password\\";i:1;s:14:\\"remember_token\\";}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:7:{i:0;s:9:\\"firstname\\";i:1;s:8:\\"lastname\\";i:2;s:5:\\"email\\";i:3;s:17:\\"email_verified_at\\";i:4;s:5:\\"phone\\";i:5;s:8:\\"password\\";i:6;s:6:\\"active\\";}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}s:19:\\"\\u0000*\\u0000authPasswordName\\";s:8:\\"password\\";s:20:\\"\\u0000*\\u0000rememberTokenName\\";s:14:\\"remember_token\\";s:14:\\"\\u0000*\\u0000accessToken\\";N;}}s:10:\\"\\u0000*\\u0000touches\\";a:0:{}s:10:\\"timestamps\\";b:1;s:13:\\"usesUniqueIds\\";b:0;s:9:\\"\\u0000*\\u0000hidden\\";a:0:{}s:10:\\"\\u0000*\\u0000visible\\";a:0:{}s:11:\\"\\u0000*\\u0000fillable\\";a:0:{}s:10:\\"\\u0000*\\u0000guarded\\";a:1:{i:0;s:1:\\"*\\";}}s:10:\\"isRejected\\";b:0;}}s:5:\\"tries\\";i:3;s:13:\\"maxExceptions\\";N;s:7:\\"backoff\\";N;s:10:\\"retryUntil\\";N;s:7:\\"timeout\\";N;s:13:\\"failOnTimeout\\";b:0;s:17:\\"shouldBeEncrypted\\";b:0;s:3:\\"job\\";N;s:10:\\"connection\\";N;s:5:\\"queue\\";N;s:5:\\"delay\\";N;s:11:\\"afterCommit\\";N;s:10:\\"middleware\\";a:0:{}s:7:\\"chained\\";a:0:{}s:15:\\"chainConnection\\";N;s:10:\\"chainQueue\\";N;s:19:\\"chainCatchCallbacks\\";N;}"}}	0	\N	1727352247	1727352247
\.


--
-- Data for Name: media; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.media (id, model_type, model_id, uuid, collection_name, name, file_name, mime_type, disk, conversions_disk, size, manipulations, custom_properties, generated_conversions, responsive_images, order_column, created_at, updated_at) FROM stdin;
1	App\\Models\\User	4	c03fa36c-dadd-4f8f-b8dc-c29ee500566d	personal-attachments	OhpjsOphdXTOWNCnoWz0yBUZQIpghcnGXk1aHXOD	OhpjsOphdXTOWNCnoWz0yBUZQIpghcnGXk1aHXOD.jpg	image/jpeg	public	public	327615	[]	{"identity_document_type":"5f621ba9-e9cb-4586-bf96-dbfb2417ccf5","identity_document_number":"2999999","expires_at":"2024-10-31 00:00:00"}	[]	[]	1	2024-09-12 10:30:19	2024-09-12 10:30:19
2	App\\Models\\MerchantAccount	3	890b3979-32a2-4d21-876d-8fc8f09bc19d	company-attachments	01J7JS6216T9TK5WNKF8Y60DV3	01J7JS6216T9TK5WNKF8Y60DV3.jpg	image/jpeg	public	public	327615	[]	[]	[]	[]	1	2024-09-12 10:31:44	2024-09-12 10:31:44
3	App\\Models\\User	2	4c59bade-233d-4ebe-8357-d168df792fa2	personal-attachments	FYmCxkeB4Z7qKkpY7CwliN5cUScl5faAjrXnBUxD	FYmCxkeB4Z7qKkpY7CwliN5cUScl5faAjrXnBUxD.jpg	image/jpeg	public	public	957899	[]	{"identity_document_type":"38ca7e54-61eb-4678-80b0-6630fdfdbeb1","identity_document_number":"23456789A","expires_at":"2024-10-31 00:00:00"}	[]	[]	1	2024-09-16 09:48:54	2024-09-16 09:48:54
4	App\\Models\\User	2	d9bdd79a-c6f7-4eb0-8d34-57c13b84e91a	personal-attachments	GcoYRPmDDv2rOQitslHOagXmRaF5l5RPflYTaVQo	GcoYRPmDDv2rOQitslHOagXmRaF5l5RPflYTaVQo.jpg	image/jpeg	public	public	957899	[]	{"identity_document_type":"38ca7e54-61eb-4678-80b0-6630fdfdbeb1","identity_document_number":"23456789A","expires_at":"2024-10-31 00:00:00","identity_document_attachment":"9cfbc4b9-e085-4208-a155-8aced7755eeb\\/personal-attachments\\/GcoYRPmDDv2rOQitslHOagXmRaF5l5RPflYTaVQo.jpg"}	[]	[]	2	2024-09-16 09:50:24	2024-09-16 09:53:45
6	App\\Models\\MerchantAccount	1	116687a5-6aad-4af7-b962-4574c0490368	company-attachments	01J7X0E24JT9ZXTDXX27Y89SRJ	01J7X0E24JT9ZXTDXX27Y89SRJ.jpg	image/jpeg	public	public	548769	[]	[]	[]	[]	2	2024-09-16 09:54:00	2024-09-16 09:54:00
7	App\\Models\\User	3	5ef62cc1-21fb-478e-8444-6d5844c5d664	personal-attachments	tgzuAcPeunL0uWbdZ02iLITlkTusak89u5ijkH33	tgzuAcPeunL0uWbdZ02iLITlkTusak89u5ijkH33.pdf	application/pdf	public	public	482776	[]	{"identity_document_type":"265cb22a-0f64-4004-9863-d7e3a82aadb0","identity_document_number":"20GA00370","expires_at":"2026-11-11 00:00:00"}	[]	[]	1	2024-09-18 10:52:42	2024-09-18 10:52:42
8	App\\Models\\MerchantAccount	2	ce054dfe-bd5c-4f71-8f0d-199adc8c466d	company-attachments	01J828T61R7QQCG7B8BD7J1MAM	01J828T61R7QQCG7B8BD7J1MAM.pdf	application/pdf	public	public	482776	[]	[]	[]	[]	1	2024-09-18 10:53:28	2024-09-18 10:53:28
10	App\\Models\\User	6	a98c3a3a-7262-43dd-9a7a-c50b14595d9a	personal-attachments	Y6edrJEiUUMMyONkvnAS79fr8p2YtOSDPidkZBEF	Y6edrJEiUUMMyONkvnAS79fr8p2YtOSDPidkZBEF.png	image/png	public	public	99165	[]	{"identity_document_type":"5f621ba9-e9cb-4586-bf96-dbfb2417ccf5","identity_document_number":"83893jf892892882899828289883883","expires_at":"2024-10-21 00:00:00"}	[]	[]	2	2024-09-20 09:42:49	2024-09-20 09:42:49
11	App\\Models\\User	6	d6c43b1b-bf0b-467e-8469-50ef04f8cc37	personal-attachments	RolG33EnHf1dT23zH0dNLWjxyOPt2dsqCWTchk1v	RolG33EnHf1dT23zH0dNLWjxyOPt2dsqCWTchk1v.png	image/png	public	public	99165	[]	{"identity_document_type":"5f621ba9-e9cb-4586-bf96-dbfb2417ccf5","identity_document_number":"83893jf892892882899828289883883","expires_at":"2024-10-28 00:00:00"}	[]	[]	3	2024-09-20 09:43:03	2024-09-20 09:43:03
12	App\\Models\\MerchantAccount	5	605a7659-b150-4c30-bd9c-7595d35cf320	company-attachments	01J879WCV4X88GTD75TW1VK54J	01J879WCV4X88GTD75TW1VK54J.jpg	image/jpeg	public	public	54485	[]	[]	[]	[]	1	2024-09-20 09:48:21	2024-09-20 09:48:21
13	App\\Models\\User	5	ad5a8607-f229-401f-a893-ee75f4e605b5	personal-attachments	7sKgz1by9lc6YPn7ljMuyS9nnuPYZEWBS8CsJtxy	7sKgz1by9lc6YPn7ljMuyS9nnuPYZEWBS8CsJtxy.jpg	image/jpeg	public	public	173418	[]	{"identity_document_type":"38ca7e54-61eb-4678-80b0-6630fdfdbeb1","identity_document_number":"61235821347","expires_at":"2024-10-31 00:00:00"}	[]	[]	1	2024-09-24 10:27:35	2024-09-24 10:27:35
\.


--
-- Data for Name: media_types; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.media_types (id, name, created_at, updated_at, uuid) FROM stdin;
1	CNI	\N	\N	5f621ba9-e9cb-4586-bf96-dbfb2417ccf5
2	Passeport	\N	\N	265cb22a-0f64-4004-9863-d7e3a82aadb0
3	Séjour	\N	\N	38ca7e54-61eb-4678-80b0-6630fdfdbeb1
\.


--
-- Data for Name: merchant_account_service; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.merchant_account_service (id, url, active, service_id, merchant_account_id, created_at, updated_at) FROM stdin;
\.


--
-- Data for Name: merchant_accounts; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.merchant_accounts (id, company_name, company_creation_date, nickname, email, phone, slug, website, active, industry_sector_id, city_id, owner_id, created_at, updated_at, nif, profile_status, profile_validated_at, in_live_mode) FROM stdin;
1	MONECTYSLAB	2024-09-15	MONECTYS	khaled.ouro@bakoai.pro	062389452	MR_1726051557	\N	t	5	1	2	2024-09-11 11:45:57	2024-09-16 09:54:37	82734612ZERIU	validated	2024-09-16 09:54:37	f
2	AYIMAN	2024-05-01	AYIMAN	giovanni.ayimambenwe@monectyslab.com	074416546	MR_1726051862	\N	t	2	2	3	2024-09-11 11:51:02	2024-09-18 11:46:13	G122353	validated	2024-09-18 11:04:45	t
4	Barrera and Drake Plc	\N	Quinn	mozujuxom@mailinator.com	074464125	MR_1726816109	https://www.tahoqadocogi.net	t	1	1	5	2024-09-20 08:08:29	2024-09-20 08:09:23	\N	incomplete	\N	f
3	GOH	2024-09-08	POH	gedeob@sde.cf	075772768	MR_1726063868	\N	t	2	2	4	2024-09-11 15:11:08	2024-09-26 13:04:07	sgd	validated	2024-09-26 13:04:07	f
5	patte de velours2	2023-11-23	Oyem	adembigondjo@gmail.com	074907607	MR_1726820941	https://chatgpt.com/	t	1	2	6	2024-09-20 09:29:01	2024-09-26 13:15:48	82998182891818912	validated	2024-09-26 13:15:48	f
\.


--
-- Data for Name: migrations; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.migrations (id, migration, batch) FROM stdin;
1	0001_01_01_000000_create_users_table	1
2	0001_01_01_000001_create_cache_table	1
3	0001_01_01_000002_create_jobs_table	1
4	2024_03_06_152558_create_countries_table	1
5	2024_03_06_165111_create_operators_table	1
6	2024_03_06_183636_create_industry_sectors_table	1
7	2024_03_06_183907_create_cities_table	1
8	2024_03_06_191346_create_apis_table	1
9	2024_03_06_191846_create_services_table	1
10	2024_03_06_210616_create_pivot_table_operator_service	1
11	2024_03_06_211434_create_type_transactions_table	1
12	2024_03_06_212407_create_operator_type_transactions_table	1
13	2024_03_06_213019_create_merchant_accounts_table	1
14	2024_03_06_220329_create_ip_addresses_table	1
15	2024_03_06_221338_create_fee_schedules_table	1
16	2024_03_06_222519_create_operation_accounts_table	1
17	2024_03_06_225054_create_urls_table	1
18	2024_03_06_225746_create_merchant_account_service_pivot_table	1
19	2024_03_06_230155_create_pivot_table_operation_account_type_transaction	1
20	2024_03_06_231541_create_transaction_events_table	1
21	2024_03_06_233411_create_callbacks_table	1
22	2024_03_06_235147_create_transaction_urls_table	1
23	2024_03_06_235301_create_transactions_table	1
24	2024_03_06_235421_create_transaction_histories_table	1
25	2024_03_07_000413_create_repatriation_account_types_table	1
26	2024_03_07_000601_create_permission_tables	1
27	2024_03_07_000800_add_repatriation_account_type_foreign_key_to_fee_schedules_table	1
28	2024_03_07_001345_create_repatriation_accounts_table	1
29	2024_03_07_002059_create_repatriation_requests_table	1
30	2024_03_07_002651_create_repatriation_transactions_table	1
31	2024_03_13_075243_create_media_types_table	1
32	2024_03_25_081448_add_client_credentials_to_operation_accounts_table	1
33	2024_04_16_164217_create_api_merchant_account_pivot_table	1
34	2024_04_17_091423_add_environment_column_in_operation_accounts_table	1
35	2024_04_17_092711_change_some_columns_in_operation_accounts_table	1
36	2024_04_17_095719_add_secret_key_to_operation_accounts_table	1
37	2024_04_17_100035_drop_encryption_key_from_merchant_accounts_table	1
38	2024_04_22_093829_update_transactions_table	1
39	2024_04_22_100709_update_transaction_events_table	1
40	2024_04_22_100750_update_transaction_histories_table	1
41	2024_04_22_112923_update_urls_table	1
42	2024_04_23_084145_update_operators_table	1
43	2024_04_23_090109_add_unique_constraint_to_slug_in_operators_table	1
44	2024_04_23_103809_add_length_to_name_column_in_services_table	1
45	2024_04_23_113140_add_length_to_name_column_in_type_transactions_table	1
46	2024_04_24_142604_add_operator_code_column_to_ip_addresses_table	1
47	2024_04_29_083827_update_fee_schedules_table	1
48	2024_04_29_115617_add_columns_to_fee_schedules_table	1
49	2024_04_30_095642_make_password_nullable_in_users_table	1
50	2024_04_30_104644_create_verification_codes_table	1
51	2024_04_30_112458_create_personal_access_tokens_table	1
52	2024_05_01_121451_add_uuid_column_to_users_table	1
53	2024_05_01_140015_add_unique_contraint_to_phone_column_in_users_table	1
54	2024_05_03_090502_update_urls_table	1
55	2024_05_03_100555_add_uuid_column_to_urls_table	1
56	2024_05_09_175028_update_transaction_url_table_name_in_local	1
57	2024_05_11_231855_add_path_column_to_apis_table	1
58	2024_05_12_003334_add_order_column_in_apis_table	1
59	2024_05_12_011204_add_unique_constraint_to_order_column_in_apis_table	1
60	2024_05_15_103905_update_merchant_accounts_table	1
61	2024_05_15_121650_create_media_table	1
62	2024_05_15_141331_add_uuid_column_in_media_types_table	1
63	2024_05_21_072146_add_validated_column_in_merchant_accounts_table	1
64	2024_05_22_103004_add_parent_id_column_in_users_table	1
65	2024_05_22_162502_add_unique_constraint_for_code_column_in_operation_accounts_table	1
66	2024_05_22_185703_add_image_path_column_in_operators_table	1
67	2024_05_27_092944_add_profile_validation_status_column_in_merchant_accounts_table	1
68	2024_05_27_093803_rename_profile_validation_status_in_merchant_accounts_table	1
69	2024_05_27_094607_rename_validated_at_in_merchant_accounts_table	1
70	2024_05_27_154630_drop_profile_validated_at_column_type_in_merchant_accounts_table	1
71	2024_05_27_155026_add_profile_validated_at_column_in_merchant_accounts_table	1
72	2024_05_29_081421_create_tests_table	1
73	2024_05_29_081805_create_operation_account_test_table	1
74	2024_05_29_114609_add_type_transaction_foreign_key_in_tests_table	1
75	2024_05_29_123711_add_is_in_production_column_in_merchant_accounts_table	1
76	2024_05_29_124158_rename_is_in_production_column_in_merchant_accounts_table	1
77	2024_05_30_120450_create_transaction_test_table	1
78	2024_05_30_120818_create_transaction_table	1
79	2024_06_04_081742_update_transaction_test_table	1
80	2024_06_07_104440_rename_transaction_events_table	1
81	2024_06_18_083235_create_profile_validations_table	1
82	2024_06_26_214043_add_occurrences_column_in_tests_table	1
83	2024_06_26_225637_rename_cn_go_live_column_to_in_live_mode_in_merchant_accounts_table	1
84	2024_07_04_102418_update_transaction_table	1
85	2024_07_09_130523_aupdate_column_in_repatriation_account_types_table	1
86	2024_07_09_131027_update_column_in_repatriation_accounts_table	1
87	2024_07_09_131452_add_uuid_column_in_repatriation_requests_table	1
88	2024_07_09_132536_add_repatriation_threshold_amount_in_operation_accounts_table	1
89	2024_07_10_121735_rename_duration_column_in_repatriation_account_types_table	1
90	2024_07_10_233125_drop_uuid_column_from_repatriation_accounts_table	1
91	2024_07_11_134650_update_mode_column_in_repatriation_account_types_table	1
92	2024_07_12_124008_add_reference_constraint_in_repatriation_requests_table	1
93	2024_07_12_124511_add_status_column_in_repatriation_requests_table	1
94	2024_07_15_115810_update_default_status_value_in_repatriation_requests_table	1
95	2024_07_18_070332_add_column_to_operation_accounts_table	1
96	2024_07_18_102801_create_repatriation_fee_schedules_table	1
97	2024_07_23_130312_add_account_number_mask_column_to_repatriation_account_types_table	1
98	2024_07_24_120032_add_columns_to_repatriation_account_types_table	1
99	2024_07_30_084427_create_repatriation_operations_table	1
100	2024_07_30_085502_create_repatriation_operators_table	1
101	2024_07_30_090841_add_relations_to_repatriation_account_types_table	1
102	2024_07_30_092202_remove_some_columns_from_repatriation_account_types_table	1
103	2024_07_30_104156_add_is_instant_column_in_repatriation_account_types_table	1
104	2024_08_01_105836_remove_automatable_column_from_repatriation_accounts_table	1
105	2024_08_01_114010_add_repatriation_account_foreign_key_in_operation_accounts_table	1
106	2024_08_05_092545_rename_automatable_column_in_operation_accounts_table	1
107	2024_08_26_135832_create_transaction_event_table	1
108	2024_08_26_135832_create_transaction_history_table	1
109	2024_09_24_082349_add_unique_constraint_to_name_column_in_cities_table	2
\.


--
-- Data for Name: model_has_permissions; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.model_has_permissions (permission_id, model_type, model_id) FROM stdin;
\.


--
-- Data for Name: model_has_roles; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.model_has_roles (role_id, model_type, model_id) FROM stdin;
\.


--
-- Data for Name: operation_account_test; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.operation_account_test (id, operation_account_id, test_id, response_code, created_at, updated_at) FROM stdin;
\.


--
-- Data for Name: operation_account_type_transaction; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.operation_account_type_transaction (id, active, operation_account_id, operator_type_transaction_id, created_at, updated_at) FROM stdin;
1	t	1	1	2024-09-11 11:45:57	2024-09-11 11:45:57
2	t	1	2	2024-09-11 11:45:57	2024-09-11 11:45:57
3	t	1	3	2024-09-11 11:45:57	2024-09-11 11:45:57
4	t	1	4	2024-09-11 11:45:57	2024-09-11 11:45:57
5	t	1	5	2024-09-11 11:45:57	2024-09-11 11:45:57
6	t	2	1	2024-09-11 11:51:02	2024-09-11 11:51:02
7	t	2	2	2024-09-11 11:51:02	2024-09-11 11:51:02
8	t	2	3	2024-09-11 11:51:02	2024-09-11 11:51:02
9	t	2	4	2024-09-11 11:51:02	2024-09-11 11:51:02
10	t	2	5	2024-09-11 11:51:02	2024-09-11 11:51:02
11	t	3	1	2024-09-11 15:11:08	2024-09-11 15:11:08
12	t	3	2	2024-09-11 15:11:08	2024-09-11 15:11:08
13	t	3	3	2024-09-11 15:11:08	2024-09-11 15:11:08
14	t	3	4	2024-09-11 15:11:08	2024-09-11 15:11:08
15	t	3	5	2024-09-11 15:11:08	2024-09-11 15:11:08
22	t	6	1	2024-09-18 11:46:13	2024-09-18 11:46:13
23	t	6	3	2024-09-18 11:46:13	2024-09-18 11:46:13
24	t	6	5	2024-09-18 11:46:13	2024-09-18 11:46:13
25	t	7	1	2024-09-20 08:08:29	2024-09-20 08:08:29
26	t	7	2	2024-09-20 08:08:29	2024-09-20 08:08:29
27	t	7	3	2024-09-20 08:08:29	2024-09-20 08:08:29
28	t	7	4	2024-09-20 08:08:29	2024-09-20 08:08:29
29	t	7	5	2024-09-20 08:08:29	2024-09-20 08:08:29
30	t	8	1	2024-09-20 09:29:02	2024-09-20 09:29:02
31	t	8	2	2024-09-20 09:29:02	2024-09-20 09:29:02
32	t	8	3	2024-09-20 09:29:02	2024-09-20 09:29:02
33	t	8	4	2024-09-20 09:29:02	2024-09-20 09:29:02
34	t	8	5	2024-09-20 09:29:02	2024-09-20 09:29:02
\.


--
-- Data for Name: operation_accounts; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.operation_accounts (id, code, name, balance, active, merchant_account_id, created_at, updated_at, client_id, client_secret, environment, secret_key, repatriation_threshold_amount, max_balance, repatriation_max_amount_per_day, repatriation_max_amount_per_week, repatriation_max_amount_per_month, has_automatable_repatriation, repatriation_account_id) FROM stdin;
1	ACC_66E174E5ED6A5	Compte TEST	5000	t	1	2024-09-11 11:45:57	2024-09-11 11:45:57	\N	\N	TEST	eyJpdiI6IlVkRGV4YnNXbHBlTlc2bXEiLCJ2YWx1ZSI6IlJDWGdCWjhDeG5mZE9kbmZtOFVtZFJIODlFeWw5YlBXWExYNko1T0c0WUw4bm9UTUIxSG9DUm9Oc0ZzPSIsIm1hYyI6IiIsInRhZyI6Imc3T2QzaUNqaUcvRjFUeE1HR1REc2c9PSJ9	0	10000000	2000000	5000000	10000000	f	\N
7	ACC_66ED1F6D62B4C	Compte TEST	5000	t	4	2024-09-20 08:08:29	2024-09-20 08:08:29	\N	\N	TEST	eyJpdiI6InBVOTdncHFjampDZVFSc0YiLCJ2YWx1ZSI6Ii9Cckw4OTRkOHBkc2xxM1ZwNkVaWG9RMVNqcExJZjNuYVJUL3RmdVpsWHdNbG4vL1l2aUtjZU5aMFBjPSIsIm1hYyI6IiIsInRhZyI6IlZjSFRIL2FVNTZ6R0lTRUFIRFVoZXc9PSJ9	0	10000000	2000000	5000000	10000000	f	\N
8	ACC_66ED324DF3DED	Compte TEST	5000	t	5	2024-09-20 09:29:02	2024-09-20 09:29:02	\N	\N	TEST	eyJpdiI6IjNPbGpoQmxmY216ZWRDdjAiLCJ2YWx1ZSI6IjUxenk4elc0Ykt5N3BnYnFuZ0s3QzZYYnRXNllLT0xWeFBjZk03MXZ6NHR2TFNLSDVYMnVuZG5tb0p3PSIsIm1hYyI6IiIsInRhZyI6Ing5Z1lOdFFIeVFldlhCT3RUbGxxVEE9PSJ9	0	10000000	2000000	5000000	10000000	f	\N
3	ACC_66E1A4FC989C2	Compte TEST	6600	t	3	2024-09-11 15:11:08	2024-09-11 15:11:08	\N	\N	TEST	eyJpdiI6Ikl0ajhReXFHZThaY2F5Y0siLCJ2YWx1ZSI6IjByMlk4eW0yb3JGeUozRTMreUozbUlSM1BiTlgxN3lKTldDcTdUK2Y0dVR3Tzk5S1pwTHVWdXl4ejJvPSIsIm1hYyI6IiIsInRhZyI6ImhubHpmcTJ0K21ZaWs4b0I1bmhkMGc9PSJ9	0	10000000	2000000	5000000	10000000	f	\N
2	ACC_66E17616948B3	Compte TEST	6300	t	2	2024-09-11 11:51:02	2024-09-11 11:51:02	\N	\N	TEST	eyJpdiI6IlV6YmR5RnFYMExGL0xQUjciLCJ2YWx1ZSI6IndIVUFZMkJmckU0VW01cEVWY0MzLzNtaGhMVklLRStyK0xRYk1EckplK1VqREZxbDVCV2FwRXdJRm9vPSIsIm1hYyI6IiIsInRhZyI6IjBTeXJ0djdvbkdVVjY1U00xQTZVamc9PSJ9	0	10000000	2000000	5000000	10000000	f	\N
6	ACC_66EAAF7501D5B	Compte d'opération	1080	t	2	2024-09-18 11:46:13	2024-09-26 10:50:05	\N	\N	PRODUCTION	eyJpdiI6IndadzdNOXlkWE42dkIvT3MiLCJ2YWx1ZSI6IkFnS0lwdStCZ1J2dUFlKzVKOVk2THhxclFrc05NNGV2QXZYb3RsY3lObHZoNXNDdiIsIm1hYyI6IiIsInRhZyI6ImsxMVQ5WkZ2TDB6TzJxNjcrZFZKSmc9PSJ9	500	10000000	2000000	5000000	10000000	t	1
\.


--
-- Data for Name: operator_fee_schedules; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.operator_fee_schedules (id, min, max, variable_part_cap, fixed_part, variable_part, active, operator_id, created_at, updated_at, operator_code, type_transaction_code) FROM stdin;
\.


--
-- Data for Name: operator_service; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.operator_service (id, active, operator_id, service_id) FROM stdin;
1	t	1	1
2	t	1	2
3	t	1	3
4	t	2	1
5	t	2	2
6	t	2	3
7	t	3	4
\.


--
-- Data for Name: operator_type_transaction; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.operator_type_transaction (id, active, operator_id, type_transaction_id, created_at, updated_at) FROM stdin;
1	t	1	1	\N	\N
2	t	1	2	\N	\N
3	t	2	1	\N	\N
4	t	2	2	\N	\N
5	t	3	1	\N	\N
\.


--
-- Data for Name: operators; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.operators (id, uuid, name, slug, description, regex, active, country_id, created_at, updated_at, image_path) FROM stdin;
1	055e0ef1-29ec-32d0-a32b-c6a04de7c6f6	Airtel Money	AIRTEL_MONEY	Minus voluptatem et maiores mollitia dignissimos rem fuga quasi. Neque aut facere nihil atque repudiandae veritatis praesentium aut. Ut aperiam id nostrum et sunt quod.	^07\\d{7}$	t	1	2024-09-11 11:36:28	2024-09-11 11:36:28	images/logo-airtel-money.jpg
2	2ee399ea-368f-3782-ae67-f195a8f444cb	Moov Money	MOOV_MONEY	Nostrum non velit atque. Dolore id dicta qui maxime error. Quisquam aperiam quia veritatis est id placeat eius provident. Perferendis molestiae mollitia et suscipit eligendi optio molestiae.	^06\\d{7}$	t	1	2024-09-11 11:36:28	2024-09-11 11:36:28	images/logo-moov-money.png
3	6641460a-fae8-34ef-972b-9561c2ef0409	UBA	UBA	Sunt et molestiae voluptas id maxime. Nam expedita ut id quisquam aperiam. Vero aspernatur rerum ut.	^\\d{23}$	t	1	2024-09-11 11:36:28	2024-09-11 11:36:28	images/logo-uba.png
\.


--
-- Data for Name: password_reset_tokens; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.password_reset_tokens (email, token, created_at) FROM stdin;
\.


--
-- Data for Name: permissions; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.permissions (id, name, guard_name, created_at, updated_at) FROM stdin;
\.


--
-- Data for Name: personal_access_tokens; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.personal_access_tokens (id, tokenable_type, tokenable_id, name, token, abilities, last_used_at, expires_at, created_at, updated_at) FROM stdin;
53	App\\Models\\User	3	token	ee447ff9071b22343c3f9804f0330aca0d3a625679f392490aa758144c9bbe31	["*"]	2024-09-26 11:53:31	2024-09-26 13:53:31	2024-09-26 10:24:44	2024-09-26 11:53:31
37	App\\Models\\User	3	token	5bd2ea8fe2a3c7bf8a685b3155d54e5dab2c8ffc1bd68be8e47beee7e397bcb5	["*"]	2024-09-24 16:09:32	2024-09-24 18:09:32	2024-09-24 12:53:58	2024-09-24 16:09:32
54	App\\Models\\User	1	1727343616481	f2c5e0ae2af110e433601b17c6886489d42229181344dcc70d194be8fe83b81b	["*"]	2024-09-26 10:46:26	2024-09-26 11:16:26	2024-09-26 10:40:16	2024-09-26 10:46:26
55	App\\Models\\User	2	token	d56e069dc40035c7455014ed94b49dd856b90a76c78b0574c8792f9a6c723eeb	["*"]	2024-09-26 11:53:58	2024-09-26 13:53:58	2024-09-26 11:53:55	2024-09-26 11:53:58
46	App\\Models\\User	4	token	c83b0fe40d17394fde96e6084da14299eb4175c71adae35e72062c37cb977729	["*"]	2024-09-25 11:12:41	2024-09-25 13:12:41	2024-09-25 11:05:52	2024-09-25 11:12:41
25	App\\Models\\User	6	token	cae7b1431f0948312cad2fad35999cc2bf2ca5341e12b7063dc3ea2236a11f07	["*"]	2024-09-20 11:11:45	2024-09-20 13:11:45	2024-09-20 10:07:10	2024-09-20 11:11:45
56	App\\Models\\User	1	1727352219700	ef1b48d8e139678c9f46cab2ad5d4bc8a309703ec338222c8840398804986e6c	["*"]	2024-09-26 13:15:51	2024-09-26 13:45:51	2024-09-26 13:03:39	2024-09-26 13:15:51
30	App\\Models\\User	5	token	2fca08f14b6b6a7ed96a43c023fd1e6fe7e8c28ac660c72defd73fc63d053653	["*"]	2024-09-24 10:28:21	2024-09-24 12:28:21	2024-09-24 10:26:39	2024-09-24 10:28:21
23	App\\Models\\User	5	token	bcf36bf8aa600c22e4df6ec319bfc2eb07224c15678c7bad6c060ff9fd9739e4	["*"]	2024-09-20 08:10:23	2024-09-20 10:10:23	2024-09-20 08:09:25	2024-09-20 08:10:23
57	App\\Models\\User	6	token	02e433b61636a7c18aa54de06cdfbc8b6f700c35fe031f5de9ad99d20c4829b7	["*"]	2024-09-26 14:35:28	2024-09-26 16:35:28	2024-09-26 14:32:52	2024-09-26 14:35:28
38	App\\Models\\User	4	token	a098ef5a4bb6cf636d7e8fd3f7d9fa1f743b67ae92e4121f3c8c0be5e536a528	["*"]	2024-09-24 12:55:55	2024-09-24 14:55:55	2024-09-24 12:54:52	2024-09-24 12:55:55
\.


--
-- Data for Name: profile_validations; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.profile_validations (id, reason, status, merchant_account_id, created_at, updated_at) FROM stdin;
1	Mise à jour	rejection	1	2024-09-16 09:52:38	2024-09-16 09:52:38
2	\N	acceptation	1	2024-09-16 09:54:37	2024-09-16 09:54:37
3	\N	acceptation	2	2024-09-18 11:04:45	2024-09-18 11:04:45
4	\N	acceptation	3	2024-09-26 13:04:07	2024-09-26 13:04:07
5	\N	acceptation	5	2024-09-26 13:15:48	2024-09-26 13:15:48
\.


--
-- Data for Name: repatriation_account_types; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.repatriation_account_types (id, name, description, max_processing_time, max_amount_per_transaction, max_amount_per_day, max_amount_per_week, max_amount_per_month, active, created_at, updated_at, uuid, automatable, account_number_mask, repatriation_operation_id, repatriation_operator_id, is_instant) FROM stdin;
1	Rapatriement automatique B2B de MOOV MONEY	Description Rapatriement automatique B2B de MOOV MONEY	24	500	300	2100	8400	t	2024-09-26 10:46:26	2024-09-26 10:46:26	9d19dc78-b0de-4ea4-8b3b-3ad96566a976	t	/^06\\d{7}$/	1	2	t
\.


--
-- Data for Name: repatriation_accounts; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.repatriation_accounts (id, code, name, active, account_number, repatriation_account_type_id, merchant_account_id, created_at, updated_at, mode, rapatriation_account_id, uuid) FROM stdin;
1	KUIBRNEB	RAPATRIEMENT_MOOV	t	066936356	1	2	2024-09-26 10:49:03	2024-09-26 10:49:03	\N	\N	\N
\.


--
-- Data for Name: repatriation_fee_schedules; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.repatriation_fee_schedules (id, min, max, fixed_part, variable_part, variable_part_cap, active, repatriation_account_type_id, created_at, updated_at) FROM stdin;
1	2000	25000	250	0	0	t	\N	2024-09-11 11:36:28	2024-09-11 11:36:28
2	25001	100000	0	10	0	f	\N	2024-09-11 11:36:28	2024-09-11 11:36:28
3	100001	250000	1000	5	0	f	\N	2024-09-11 11:36:28	2024-09-11 11:36:28
4	250001	500000	0	3	0	t	\N	2024-09-11 11:36:28	2024-09-11 11:36:28
5	500001	100000000	2000	1	50000	t	\N	2024-09-11 11:36:28	2024-09-11 11:36:28
\.


--
-- Data for Name: repatriation_operations; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.repatriation_operations (id, uuid, code, description, active, created_at, updated_at) FROM stdin;
1	9cfbc19a-93b5-4b87-8fc4-b3de56f22b5a	B2B	\N	t	2024-09-11 11:36:28	2024-09-11 11:36:28
2	9cfbc19a-9492-4db0-847c-d2b962ec1433	B2C	\N	t	2024-09-11 11:36:28	2024-09-11 11:36:28
3	9cfbc19a-9541-4f5a-ba85-a35695b043a9	VIREMENT	\N	t	2024-09-11 11:36:28	2024-09-11 11:36:28
4	9cfbc19a-95f7-4ac3-a1a0-58d451d873fc	VISA_MASTERCARD	\N	t	2024-09-11 11:36:28	2024-09-11 11:36:28
\.


--
-- Data for Name: repatriation_operators; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.repatriation_operators (id, uuid, name, description, active, created_at, updated_at) FROM stdin;
1	9cfbc19a-9715-4765-baf0-64e214b22cf2	AIRTEL MONEY	\N	t	2024-09-11 11:36:28	2024-09-11 11:36:28
2	9cfbc19a-9806-4c25-842d-aed57b005b6e	MOOV MONEY	\N	t	2024-09-11 11:36:28	2024-09-11 11:36:28
3	9cfbc19a-98c5-41f6-9a14-438a5983ce58	UBA	\N	t	2024-09-11 11:36:28	2024-09-11 11:36:28
\.


--
-- Data for Name: repatriation_requests; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.repatriation_requests (id, reference, amount, fees, repatriation_account_id, operation_account_id, created_at, updated_at, uuid, status, active) FROM stdin;
\.


--
-- Data for Name: repatriation_transactions; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.repatriation_transactions (id, evidence, status, transaction_date, repatriation_request_id, created_at, updated_at, done, repatriation_mode, repatriation_request_reference, repatriation_account_id, amount, phone_number) FROM stdin;
3	\N	FAILED	2024-09-26 11:55:48	\N	\N	\N	\N	AUTO	REF08190291	\N	150	\N
4	\N	FAILED	2024-09-26 11:58:38	\N	\N	\N	\N	AUTO	REF08190290	\N	200	\N
5	\N	SUCCESS	2024-09-26 13:45:09	\N	\N	\N	\N	AUTO	REF08190292	\N	150	066936356
6	\N	SUCCESS	2024-09-26 13:53:38	\N	\N	\N	\N	AUTO	REF08190293	\N	200	066936356
8	\N	SUCCESS	2024-09-26 14:34:09	\N	2024-09-26 14:34:09	2024-09-26 14:34:09	\N	AUTO	REF08190294	1	150	066936356
9	\N	SUCCESS	2024-09-26 14:36:52	\N	2024-09-26 14:36:52	2024-09-26 14:36:52	\N	AUTO	REF08190295	1	150	066936356
10	\N	SUCCESS	2024-09-26 14:37:36	\N	2024-09-26 14:37:36	2024-09-26 14:37:36	\N	AUTO	REF08190296	1	150	066936356
\.


--
-- Data for Name: role_has_permissions; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.role_has_permissions (permission_id, role_id) FROM stdin;
\.


--
-- Data for Name: roles; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.roles (id, name, guard_name, created_at, updated_at) FROM stdin;
\.


--
-- Data for Name: services; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.services (id, uuid, name, description, active, created_at, updated_at) FROM stdin;
1	201cb7f8-e115-3154-bb65-cf98fdfa00be	RESTFUL	Odio totam sit aperiam magni labore ipsam quas. Fuga sunt aperiam repudiandae illo sequi. Quo et ducimus quod.	t	2024-09-11 11:36:28	2024-09-11 11:36:28
2	a9b69588-ac43-38ca-88e2-765a3e46b805	RESTLINK	Dolore et et eum saepe perspiciatis laboriosam consequatur. Impedit laboriosam neque atque ipsam. Consequatur unde doloribus et debitis.	t	2024-09-11 11:36:28	2024-09-11 11:36:28
3	24d997d5-8824-3fe2-9cbf-721f90b853e2	WEB	Veritatis neque harum eum molestias voluptas. Est adipisci ea officia ut asperiores soluta facere fuga. Sunt et tempore voluptas.	t	2024-09-11 11:36:28	2024-09-11 11:36:28
4	1aa107ac-6808-375f-9b7a-1b3394626fd6	VISA_MASTERCARD	Optio ut maiores est eligendi. Fuga qui amet atque dignissimos. Reiciendis velit omnis est deleniti quam.	t	2024-09-11 11:36:28	2024-09-11 11:36:28
\.


--
-- Data for Name: sessions; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.sessions (id, user_id, ip_address, user_agent, payload, last_activity) FROM stdin;
DQv09Gfkm47BrlGmCycTOp4Y2brQVPrcOH9aGz6P	\N	127.0.0.1	Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/129.0.0.0 Safari/537.36 Edg/129.0.0.0	YTozOntzOjY6Il90b2tlbiI7czo0MDoidzBVeWdrR2JyTHVDbzJNTUd2SFR2TUJoUnJqSGlNOGxKQmg0bFpybiI7czo5OiJfcHJldmlvdXMiO2E6MTp7czozOiJ1cmwiO3M6MzA6Imh0dHA6Ly8xOTIuMTY4LjEwLjUvbG9nLXZpZXdlciI7fXM6NjoiX2ZsYXNoIjthOjI6e3M6Mzoib2xkIjthOjA6e31zOjM6Im5ldyI7YTowOnt9fX0=	1727258002
nZyMx9Lgq4V0QZQafjfpohiwecb9m9yIhSOV7qng	\N	127.0.0.1	Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/129.0.0.0 Safari/537.36 Edg/129.0.0.0	YToyOntzOjY6Il90b2tlbiI7czo0MDoiTlpqM2lEZ3EwczlWVXRIUWRJWThDNXA4VG5xMU15dHdyb0VVVWdubyI7czo2OiJfZmxhc2giO2E6Mjp7czozOiJvbGQiO2E6MDp7fXM6MzoibmV3IjthOjA6e319fQ==	1727290024
DJCUHzIGgBwDWQ4dyc8FBfD4GSsUrv1JzVadSB6x	\N	127.0.0.1	Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/129.0.0.0 Safari/537.36 Edg/129.0.0.0	YTo0OntzOjY6Il90b2tlbiI7czo0MDoiUWlzZkVrT09SbVFLdTJhYjRMVlJQVld0V2cwOG5QQ2Z6ZEZBemVKMiI7czo5OiJfcHJldmlvdXMiO2E6MTp7czozOiJ1cmwiO3M6MzA6Imh0dHA6Ly8xOTIuMTY4LjEwLjUvbG9nLXZpZXdlciI7fXM6NjoiX2ZsYXNoIjthOjI6e3M6Mzoib2xkIjthOjA6e31zOjM6Im5ldyI7YTowOnt9fXM6MzE6ImxvZy12aWV3ZXI6c2hvcnRlci1zdGFjay10cmFjZXMiO2I6MDt9	1727176455
WRY702bI6lQnFD9yo7xmhjEqjVMj8t0KmbLQWOte	\N	127.0.0.1	Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/129.0.0.0 Safari/537.36 Edg/129.0.0.0	YToyOntzOjY6Il90b2tlbiI7czo0MDoiVlkyNU5ham1MdXB3cTdUQnVMU1pyaXlnYWlwU0EySlpBOTlyQlF2ZSI7czo2OiJfZmxhc2giO2E6Mjp7czozOiJvbGQiO2E6MDp7fXM6MzoibmV3IjthOjA6e319fQ==	1727266125
zhY4dBFzpZMrlpQMoMQRSoBm7rFomryHzAKnc9oj	\N	127.0.0.1	Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/129.0.0.0 Safari/537.36 Edg/129.0.0.0	YToyOntzOjY6Il90b2tlbiI7czo0MDoib1JnbWw5Sm9DaHh6V3dtS1NqMW84SFA5SmtEanFKYzhnM2NvOXdJRyI7czo2OiJfZmxhc2giO2E6Mjp7czozOiJvbGQiO2E6MDp7fXM6MzoibmV3IjthOjA6e319fQ==	1727302425
rgKSXgMHB4VVLY845pzqAGp1rKE9SZMlXYBWFG1v	\N	127.0.0.1	Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/129.0.0.0 Safari/537.36 Edg/129.0.0.0	YTo0OntzOjY6Il90b2tlbiI7czo0MDoiN3pmZDBLYVhqS0RvNFZZa1dZanY4NUpybUJHMThRN3JENzk5VExQdyI7czo5OiJfcHJldmlvdXMiO2E6MTp7czozOiJ1cmwiO3M6MzA6Imh0dHA6Ly8xOTIuMTY4LjEwLjUvbG9nLXZpZXdlciI7fXM6NjoiX2ZsYXNoIjthOjI6e3M6Mzoib2xkIjthOjA6e31zOjM6Im5ldyI7YTowOnt9fXM6MzE6ImxvZy12aWV3ZXI6c2hvcnRlci1zdGFjay10cmFjZXMiO2I6MDt9	1727174273
\.


--
-- Data for Name: tests; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.tests (id, uuid, name, description, result, result_code, created_at, updated_at, type_transaction_id, occurrences) FROM stdin;
1	b52ddd64-9e40-4c0e-b7da-5ca7d84e652c	Paiement succès	\N	SUCCESS	200	\N	\N	1	2
2	9764bc44-228a-407a-9cee-1cb7b25adead	Test échec	\N	FAILED	3005	\N	\N	1	2
\.


--
-- Data for Name: transaction; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.transaction (id, created_at, updated_at, created_by, updated_by, reference_id, amount, msisdn, transaction_id, operator_transaction_id, currency, country, agent, callback_url_code, failed_redirection_url_code, redirection_url_code, fees, free_info, operation_account, status, type, operator, operation, charge, is_deleted, service, account_operation_id, callback_content_type, visa_reference, callback_url, url_key, expires_at, failed_redirection_url, is_opened, is_used, redirection_url) FROM stdin;
403	2024-09-24 14:55:13.834246	2024-09-24 14:55:13.834277	ACC_66EAAF7501D5B	ACC_66EAAF7501D5B	\N	10000	074416546	REF13090148	PAY240924000120	CFA	GABON	AGENT 1	\N	\N	\N	\N	Free info	ACC_66EAAF7501D5B	FAILED	\N	UBA	PAYMENT	CUSTOMER	f	VISA_MASTERCARD	\N	\N	\N	http://192.168.10.5/amc/callback	\N	\N	\N	f	f	\N
404	2024-09-24 15:32:35.343716	2024-09-24 15:32:35.343752	ACC_66EAAF7501D5B	ACC_66EAAF7501D5B	\N	10000	074416546	REF13090150	PAY240924000121	CFA	GABON	AGENT 1	\N	\N	\N	\N	Free info	ACC_66EAAF7501D5B	FAILED	\N	UBA	PAYMENT	CUSTOMER	f	VISA_MASTERCARD	\N	\N	\N	http://192.168.10.5/amc/callback	\N	\N	6DEDD	f	f	0HQLZ
452	2024-09-24 15:39:13.872948	2024-09-24 15:39:13.872979	ACC_66EAAF7501D5B	ACC_66EAAF7501D5B	\N	10000	074416546	REF13090151	PAY240924000122	CFA	GABON	AGENT 1	\N	\N	\N	\N	Free info	ACC_66EAAF7501D5B	FAILED	\N	UBA	PAYMENT	CUSTOMER	f	VISA_MASTERCARD	\N	\N	\N	http://192.168.10.5/amc/callback	\N	\N	6DEDD	f	f	0HQLZ
453	2024-09-26 10:25:47.75939	2024-09-26 10:25:47.759421	ACC_66EAAF7501D5B	CALLBACK	\N	100	066820866	REF08190285	PAY260924000350	CFA	GABON	AGENT-1	\N	\N	\N	1	Info libre	ACC_66EAAF7501D5B	FAILED	\N	MOOV_MONEY	PAYMENT	CUSTOMER	f	RESTFUL	\N	\N	\N	UTVZO	\N	\N	\N	f	f	\N
454	2024-09-26 10:59:41.052277	2024-09-26 10:59:41.052301	ACC_66EAAF7501D5B	CALLBACK	\N	180	066820866	REF08190286	PAY260924000351	CFA	GABON	AGENT-1	\N	\N	\N	0	Info libre	ACC_66EAAF7501D5B	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	f	RESTFUL	\N	\N	\N	UTVZO	\N	\N	\N	f	f	\N
502	2024-09-26 11:23:45.684444	2024-09-26 11:23:45.684507	ACC_66EAAF7501D5B	CALLBACK	\N	180	066820866	REF08190287	PAY260924000352	CFA	GABON	AGENT-1	\N	\N	\N	0	Info libre	ACC_66EAAF7501D5B	FAILED	\N	MOOV_MONEY	PAYMENT	CUSTOMER	f	RESTFUL	\N	\N	\N	UTVZO	\N	\N	\N	f	f	\N
503	2024-09-26 11:28:19.818309	2024-09-26 11:28:19.818353	ACC_66EAAF7501D5B	CALLBACK	\N	150	066820866	REF08190288	PAY260924000353	CFA	GABON	AGENT-1	\N	\N	\N	0	Info libre	ACC_66EAAF7501D5B	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	f	RESTFUL	\N	\N	\N	UTVZO	\N	\N	\N	f	f	\N
504	2024-09-26 11:37:12.556216	2024-09-26 11:37:12.556263	ACC_66EAAF7501D5B	CALLBACK	\N	300	066820866	REF08190289	PAY260924000354	CFA	GABON	AGENT-1	\N	\N	\N	0	Info libre	ACC_66EAAF7501D5B	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	f	RESTFUL	\N	\N	\N	UTVZO	\N	\N	\N	f	f	\N
552	2024-09-26 11:55:48.500368	2024-09-26 11:55:48.5004	ACC_66EAAF7501D5B	CALLBACK	\N	150	066820866	REF08190291	PAY260924000356	CFA	GABON	AGENT-1	\N	\N	\N	0	Info libre	ACC_66EAAF7501D5B	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	f	RESTFUL	\N	\N	\N	UTVZO	\N	\N	\N	f	f	\N
553	2024-09-26 11:58:38.339769	2024-09-26 11:58:38.339815	ACC_66EAAF7501D5B	CALLBACK	\N	200	066820866	REF08190290	PAY260924000355	CFA	GABON	AGENT-1	\N	\N	\N	0	Info libre	ACC_66EAAF7501D5B	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	f	RESTFUL	\N	\N	\N	UTVZO	\N	\N	\N	f	f	\N
602	2024-09-26 13:35:40.210782	2024-09-26 13:35:40.210845	ACC_66EAAF7501D5B	CALLBACK	\N	150	066820866	REF08190291	PAY260924000357	CFA	GABON	AGENT-1	\N	\N	\N	0	Info libre	ACC_66EAAF7501D5B	FAILED	\N	MOOV_MONEY	PAYMENT	CUSTOMER	f	RESTFUL	\N	\N	\N	UTVZO	\N	\N	\N	f	f	\N
603	2024-09-26 13:45:08.579373	2024-09-26 13:45:08.579402	ACC_66EAAF7501D5B	CALLBACK	\N	150	066820866	REF08190292	PAY260924000358	CFA	GABON	AGENT-1	\N	\N	\N	0	Info libre	ACC_66EAAF7501D5B	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	f	RESTFUL	\N	\N	\N	UTVZO	\N	\N	\N	f	f	\N
604	2024-09-26 13:53:38.169123	2024-09-26 13:53:38.169156	ACC_66EAAF7501D5B	CALLBACK	\N	200	066820866	REF08190293	PAY260924000359	CFA	GABON	AGENT-1	\N	\N	\N	0	Info libre	ACC_66EAAF7501D5B	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	f	RESTFUL	\N	\N	\N	UTVZO	\N	\N	\N	f	f	\N
652	2024-09-26 14:12:23.196477	2024-09-26 14:12:23.196535	ACC_66EAAF7501D5B	CALLBACK	\N	200	066820866	REF08190293	PAY260924000360	CFA	GABON	AGENT-1	\N	\N	\N	0	Info libre	ACC_66EAAF7501D5B	FAILED	\N	MOOV_MONEY	PAYMENT	CUSTOMER	f	RESTFUL	\N	\N	\N	UTVZO	\N	\N	\N	f	f	\N
653	2024-09-26 14:13:13.767328	2024-09-26 14:13:13.767376	ACC_66EAAF7501D5B	CALLBACK	\N	100	066820866	REF08190293	PAY260924000361	CFA	GABON	AGENT-1	\N	\N	\N	0	Info libre	ACC_66EAAF7501D5B	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	f	RESTFUL	\N	\N	\N	UTVZO	\N	\N	\N	f	f	\N
702	2024-09-26 14:34:08.572833	2024-09-26 14:34:08.572878	ACC_66EAAF7501D5B	CALLBACK	\N	150	066820866	REF08190294	PAY260924000362	CFA	GABON	AGENT-1	\N	\N	\N	0	Info libre	ACC_66EAAF7501D5B	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	f	RESTFUL	\N	\N	\N	UTVZO	\N	\N	\N	f	f	\N
703	2024-09-26 14:36:52.429993	2024-09-26 14:36:52.430022	ACC_66EAAF7501D5B	CALLBACK	\N	150	066820866	REF08190295	PAY260924000363	CFA	GABON	AGENT-1	\N	\N	\N	0	Info libre	ACC_66EAAF7501D5B	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	f	RESTFUL	\N	\N	\N	UTVZO	\N	\N	\N	f	f	\N
704	2024-09-26 14:37:35.85838	2024-09-26 14:37:35.858408	ACC_66EAAF7501D5B	CALLBACK	\N	150	066820866	REF08190296	PAY260924000364	CFA	GABON	AGENT-1	\N	\N	\N	0	Info libre	ACC_66EAAF7501D5B	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	f	RESTFUL	\N	\N	\N	UTVZO	\N	\N	\N	f	f	\N
\.


--
-- Data for Name: transaction_event; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.transaction_event (id, created_at, updated_at, created_by, updated_by, reference_id, amount, msisdn, transaction_id, operator_transaction_id, currency, country, agent, callback_url_code, failed_redirection_url_code, redirection_url_code, fees, free_info, operation_account, status, type, operator, operation, charge, is_deleted, service, account_operation_id, callback_content_type, visa_reference, callback_url, url_key, expires_at, failed_redirection_url, is_opened, is_used, redirection_url) FROM stdin;
2053	2024-09-24 11:48:48.77569	2024-09-24 11:48:48.775768	ACC_66EAAF7501D5B	ACC_66EAAF7501D5B	\N	100	066820866	REF08190284	PAY240924000337	CFA	GABON	AGENT-1	\N	\N	\N	1	Info libre	ACC_66EAAF7501D5B	PENDING	\N	MOOV_MONEY	PAYMENT	CUSTOMER	f	RESTFUL	\N	application/json	\N	UTVZO	\N	\N	\N	f	f	\N
\.


--
-- Data for Name: transaction_history; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.transaction_history (id, created_at, updated_at, created_by, updated_by, reference_id, amount, msisdn, transaction_id, operator_transaction_id, currency, country, agent, callback_url_code, failed_redirection_url_code, redirection_url_code, fees, free_info, operation_account, status, type, operator, operation, charge, is_deleted, service, account_operation_id, callback_content_type, visa_reference, callback_url, url_key, expires_at, failed_redirection_url, is_opened, is_used, redirection_url) FROM stdin;
\.


--
-- Data for Name: transaction_test; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.transaction_test (id, created_at, updated_at, created_by, updated_by, amount, msisdn, transaction_id, operator_transaction_id, currency, country, agent, callback_url_code, failed_redirection_url_code, redirection_url_code, fees, free_info, operation_account, status, type, operator, operation, charge, url_key, expires_at, is_deleted, is_used, service, account_operation_id, callback_content_type, visa_reference, callback_url, response_code, merchant_response_code, failed_redirection_url, is_opened, redirection_url) FROM stdin;
1304	2024-09-16 13:07:51.229014	2024-09-16 13:07:51.60756	ACC_66E17616948B3	ACC_66E17616948B3	100	074416546	REF08190272	PAY160924000296	CFA	GABON	AGENT-1	\N	\N	\N	1	Info libre	ACC_66E17616948B3	SUCCESS	\N	AIRTEL_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	\N	application/json	\N	UTVZO	200	500	\N	f	\N
1305	2024-09-16 13:10:04.128092	2024-09-16 13:10:04.161202	ACC_66E17616948B3	ACC_66E17616948B3	100	066820866	REF08190272	PAY160924000297	CFA	GABON	AGENT-1	\N	\N	\N	1	Info libre	ACC_66E17616948B3	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	\N	application/json	\N	UTVZO	200	500	\N	f	\N
1306	2024-09-16 13:11:01.63352	2024-09-16 13:11:01.670106	ACC_66E17616948B3	ACC_66E17616948B3	100	066820866	REF08190272	PAY160924000298	CFA	GABON	AGENT-1	\N	\N	\N	1	Info libre	ACC_66E17616948B3	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	\N	application/json	\N	UTVZO	200	500	\N	f	\N
1307	2024-09-16 13:11:56.141426	2024-09-16 13:11:56.175444	ACC_66E17616948B3	ACC_66E17616948B3	5000	066820866	REF08190272	PAY160924000299	CFA	GABON	AGENT-1	\N	\N	\N	50	Info libre	ACC_66E17616948B3	FAILED	\N	MOOV_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	\N	application/json	\N	UTVZO	3005	500	\N	f	\N
1308	2024-09-16 13:45:43.785304	2024-09-16 13:45:44.093843	ACC_66E17616948B3	ACC_66E17616948B3	5000	066820866	REF08190272	PAY160924000300	CFA	GABON	AGENT-1	\N	\N	\N	50	Info libre	ACC_66E17616948B3	FAILED	\N	MOOV_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	\N	application/json	\N	UTVZO	3005	500	\N	f	\N
1352	2024-09-16 14:04:25.271342	2024-09-16 14:04:25.518618	ACC_66E17616948B3	ACC_66E17616948B3	5000	066820866	REF08190272	PAY160924000301	CFA	GABON	AGENT-1	\N	\N	\N	50	Info libre	ACC_66E17616948B3	FAILED	\N	MOOV_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	\N	application/json	\N	UTVZO	3005	500	\N	f	\N
1353	2024-09-16 14:04:58.366233	2024-09-16 14:04:58.394431	ACC_66E17616948B3	ACC_66E17616948B3	5000	066820866	REF08190272	PAY160924000302	CFA	GABON	AGENT-1	\N	\N	\N	50	Info libre	ACC_66E17616948B3	FAILED	\N	MOOV_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	\N	application/json	\N	UTVZO	3005	500	\N	f	\N
1402	2024-09-16 15:00:10.945865	2024-09-16 15:00:11.196961	ACC_66E17616948B3	ACC_66E17616948B3	1200	066820866	REF08190272	PAY160924000303	CFA	GABON	AGENT-1	\N	\N	\N	12	Info libre	ACC_66E17616948B3	FAILED	\N	MOOV_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	2	application/json	\N	UTVZO	3005	500	\N	f	\N
1452	2024-09-16 15:11:51.641288	2024-09-16 15:11:51.833911	ACC_66E17616948B3	ACC_66E17616948B3	100	066820866	REF08190272	GCH160924000304	CFA	GABON	AGENT-1	\N	\N	\N	1	Info libre	ACC_66E17616948B3	SUCCESS	B2C	MOOV_MONEY	GIVE_CHANGE	CUSTOMER	\N	\N	f	f	RESTFUL	2	application/json	\N	UTVZO	200	500	\N	f	\N
1453	2024-09-16 15:17:49.666927	2024-09-16 15:17:49.741652	ACC_66E17616948B3	ACC_66E17616948B3	100	074416546	REF08190273	PAY160924000307	CFA	GABON	AGENT-1	\N	\N	\N	1	Info libre	ACC_66E17616948B3	SUCCESS	\N	AIRTEL_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	2	application/json	\N	UTVZO	200	500	\N	f	\N
1454	2024-09-16 15:18:19.823897	2024-09-16 15:18:19.852851	ACC_66E17616948B3	ACC_66E17616948B3	1200	074416546	REF08190274	PAY160924000308	CFA	GABON	AGENT-1	\N	\N	\N	12	Info libre	ACC_66E17616948B3	FAILED	\N	AIRTEL_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	2	application/json	\N	UTVZO	3005	500	\N	f	\N
1457	2024-09-18 10:34:05.486355	2024-09-18 10:34:06.000505	ACC_66E17616948B3	ACC_66E17616948B3	1200	074416546	REF08190276	PAY180924000311	CFA	GABON	AGENT-1	\N	\N	\N	12	Info libre	ACC_66E17616948B3	FAILED	\N	AIRTEL_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	2	application/json	\N	UTVZO	3005	3005	\N	f	\N
1458	2024-09-18 10:40:08.757965	2024-09-18 10:40:08.79355	ACC_66E17616948B3	ACC_66E17616948B3	1500	074416546	REF08190277	PAY180924000312	CFA	GABON	AGENT-1	\N	\N	\N	15	Info libre	ACC_66E17616948B3	FAILED	\N	AIRTEL_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	2	application/json	\N	UTVZO	3005	3005	\N	f	\N
1459	2024-09-18 10:42:59.633797	2024-09-18 10:42:59.848034	ACC_66E17616948B3	ACC_66E17616948B3	500	066820866	REF08190278	PAY180924000313	CFA	GABON	AGENT-1	\N	\N	\N	5	Info libre	ACC_66E17616948B3	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	2	application/json	\N	UTVZO	200	200	\N	f	\N
1460	2024-09-18 10:43:21.526668	2024-09-18 10:43:21.559624	ACC_66E17616948B3	ACC_66E17616948B3	100	066820866	REF08190279	PAY180924000314	CFA	GABON	AGENT-1	\N	\N	\N	1	Info libre	ACC_66E17616948B3	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	2	application/json	\N	UTVZO	200	200	\N	f	\N
1472	2024-09-20 15:22:29.114349	2024-09-20 15:22:29.174962	ACC_66E17616948B3	ACC_66E17616948B3	100	066820866	REF08190280	PAY200924000326	CFA	GABON	AGENT-1	\N	\N	\N	1	Info libre	ACC_66E17616948B3	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	2	application/json	\N	UTVZO	200	200	\N	f	\N
1473	2024-09-20 16:01:24.604143	2024-09-20 16:01:24.739408	ACC_66E17616948B3	ACC_66E17616948B3	100	066820866	REF08190281	PAY200924000327	CFA	GABON	AGENT-1	\N	\N	\N	1	Info libre	ACC_66E17616948B3	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	2	application/json	\N	UTVZO	200	200	\N	f	\N
1476	2024-09-23 12:27:35.317359	2024-09-23 12:27:35.388609	ACC_66E17616948B3	ACC_66E17616948B3	100	066820866	REF08190282	PAY230924000330	CFA	GABON	AGENT-1	\N	\N	\N	1	Info libre	ACC_66E17616948B3	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	2	application/json	\N	UTVZO	200	200	\N	f	\N
1502	2024-09-24 11:42:07.068024	2024-09-24 11:42:07.223771	ACC_66E17616948B3	ACC_66E17616948B3	100	066820866	REF08190283	PAY240924000333	CFA	GABON	AGENT-1	\N	\N	\N	1	Info libre	ACC_66E17616948B3	SUCCESS	\N	MOOV_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	2	application/json	\N	UTVZO	200	200	\N	f	\N
1503	2024-09-24 11:42:29.772858	2024-09-24 11:42:30.056942	ACC_66E1A4FC989C2	ACC_66E1A4FC989C2	200	066820866	REope33F081p	PAY240924000334	CFA	GABON	AGENT-1	\N	\N	\N	2	Info libre	ACC_66E1A4FC989C2	SUCCESS	\N	MOOV_MONEY	PAYMENT	MERCHANT	\N	\N	f	f	RESTFUL	3	application/xml	\N	7DPKT	200	0	\N	f	\N
1504	2024-09-24 11:44:06.479634	2024-09-24 11:44:06.676481	ACC_66E1A4FC989C2	ACC_66E1A4FC989C2	200	066820866	REopewww33F081p	PAY240924000335	CFA	GABON	AGENT-1	\N	\N	\N	2	Info libre	ACC_66E1A4FC989C2	SUCCESS	\N	MOOV_MONEY	PAYMENT	MERCHANT	\N	\N	f	f	RESTFUL	3	application/xml	\N	7DPKT	200	0	\N	f	\N
1505	2024-09-24 12:23:12.224754	2024-09-24 12:23:12.493152	ACC_66E1A4FC989C2	ACC_66E1A4FC989C2	200	077002872	RE090eue0141	PAY240924000338	CFA	GABON	AGENT 1	\N	\N	\N	2	Free info	ACC_66E1A4FC989C2	SUCCESS	\N	AIRTEL_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	3	application/xml	\N	7DPKT	200	0	\N	f	\N
1506	2024-09-24 12:33:21.250988	2024-09-24 12:33:21.464567	ACC_66E1A4FC989C2	ACC_66E1A4FC989C2	200	066820866	REope33F0817	PAY240924000339	CFA	GABON	AGENT-1	\N	\N	\N	2	Info libre	ACC_66E1A4FC989C2	SUCCESS	\N	MOOV_MONEY	PAYMENT	MERCHANT	\N	\N	f	f	RESTFUL	3	application/xml	\N	7DPKT	200	0	\N	f	\N
1507	2024-09-24 12:33:29.02417	2024-09-24 12:33:29.218602	ACC_66E1A4FC989C2	ACC_66E1A4FC989C2	200	077002872	RE0900e0141	PAY240924000340	CFA	GABON	AGENT 1	\N	\N	\N	2	Free info	ACC_66E1A4FC989C2	SUCCESS	\N	AIRTEL_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	3	application/xml	\N	7DPKT	200	0	\N	f	\N
1508	2024-09-24 13:16:50.163987	2024-09-24 13:16:50.392152	ACC_66E1A4FC989C2	ACC_66E1A4FC989C2	200	066820866	REope33F0817	GCH240924000341	CFA	GABON	AGENT-1	\N	\N	\N	2	Info libre	ACC_66E1A4FC989C2	SUCCESS	B2C	MOOV_MONEY	GIVE_CHANGE	MERCHANT	\N	\N	f	f	RESTFUL	3	application/xml	\N	7DPKT	200	0	\N	f	\N
1552	2024-09-24 13:29:29.147945	2024-09-24 13:29:29.501937	ACC_66E1A4FC989C2	ACC_66E1A4FC989C2	200	066820866	REope33F0818	GCH240924000342	CFA	GABON	AGENT-1	\N	\N	\N	2	Info libre	ACC_66E1A4FC989C2	SUCCESS	B2C	MOOV_MONEY	GIVE_CHANGE	MERCHANT	\N	\N	f	f	RESTFUL	3	application/xml	\N	7DPKT	200	0	\N	f	\N
1553	2024-09-24 13:29:54.856279	2024-09-24 13:29:55.045076	ACC_66E1A4FC989C2	ACC_66E1A4FC989C2	2000	066820866	REope33F0819	GCH240924000343	CFA	GABON	AGENT-1	\N	\N	\N	20	Info libre	ACC_66E1A4FC989C2	FAILED	B2C	MOOV_MONEY	GIVE_CHANGE	MERCHANT	\N	\N	f	f	RESTFUL	3	application/xml	\N	7DPKT	3005	0	\N	f	\N
1554	2024-09-24 13:30:21.593292	2024-09-24 13:30:21.843429	ACC_66E1A4FC989C2	ACC_66E1A4FC989C2	2000	066820866	REope33F0820	PAY240924000344	CFA	GABON	AGENT-1	\N	\N	\N	20	Info libre	ACC_66E1A4FC989C2	FAILED	\N	MOOV_MONEY	PAYMENT	MERCHANT	\N	\N	f	f	RESTFUL	3	application/xml	\N	7DPKT	3005	0	\N	f	\N
1555	2024-09-24 13:30:33.03377	2024-09-24 13:30:33.209806	ACC_66E1A4FC989C2	ACC_66E1A4FC989C2	200	066820866	REope33F0821	PAY240924000345	CFA	GABON	AGENT-1	\N	\N	\N	2	Info libre	ACC_66E1A4FC989C2	SUCCESS	\N	MOOV_MONEY	PAYMENT	MERCHANT	\N	\N	f	f	RESTFUL	3	application/xml	\N	7DPKT	200	0	\N	f	\N
1602	2024-09-26 09:20:29.920862	2024-09-26 09:20:30.008519	ACC_66E1A4FC989C2	ACC_66E1A4FC989C2	200	077002872	RE0990e0141	PAY260924000346	CFA	GABON	AGENT 1	\N	\N	\N	2	Free info	ACC_66E1A4FC989C2	SUCCESS	\N	AIRTEL_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	3	application/xml	\N	7DPKT	200	0	\N	f	\N
1603	2024-09-26 09:24:57.953045	2024-09-26 09:24:57.977176	ACC_66E1A4FC989C2	ACC_66E1A4FC989C2	200	077002872	RE0980e0141	PAY260924000347	CFA	GABON	AGENT 1	\N	\N	\N	2	Free info	ACC_66E1A4FC989C2	SUCCESS	\N	AIRTEL_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	3	application/xml	\N	7DPKT	200	0	\N	f	\N
1604	2024-09-26 09:40:36.287334	2024-09-26 09:40:36.314222	ACC_66E1A4FC989C2	ACC_66E1A4FC989C2	200	077002872	RE0980e0101	PAY260924000348	CFA	GABON	SELECT *	\N	\N	\N	2	Free info	ACC_66E1A4FC989C2	SUCCESS	\N	AIRTEL_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	3	application/xml	\N	7DPKT	200	0	\N	f	\N
1605	2024-09-26 09:41:51.477041	2024-09-26 09:41:51.512914	ACC_66E1A4FC989C2	ACC_66E1A4FC989C2	200	077002872	RE0980k0101	PAY260924000349	CFA	GABON	*********SELECT	\N	\N	\N	2	Free info	ACC_66E1A4FC989C2	SUCCESS	\N	AIRTEL_MONEY	PAYMENT	CUSTOMER	\N	\N	f	f	RESTFUL	3	application/xml	\N	7DPKT	200	0	\N	f	\N
\.


--
-- Data for Name: transaction_url; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.transaction_url (id, created_at, updated_at, created_by, updated_by, amount, msisdn, transaction_id, operator_transaction_id, currency, country, agent, callback_url_code, failed_redirection_url_code, redirection_url_code, fees, free_info, operation_account, status, type, operator, operation, charge, is_deleted, is_used, service, account_operation_id, callback_content_type, visa_reference, callback_url, url_key, expires_at, failed_redirection_url, is_opened, redirection_url) FROM stdin;
1153	2024-09-16 15:45:05.675995	2024-09-16 15:45:05.676015	ACC_66E17616948B3	ACC_66E17616948B3	200	\N	REF13090143	PAY160924000113	CFA	GABON	AGENT 1	UTVZO	\N	\N	\N	Free info	ACC_66E17616948B3	PENDING	\N	\N	PAYMENT	CUSTOMER	f	f	WEB	\N	application/json	\N	https://bakoai.pro/testcb/getIt.php	QUNDXzY2RTE3NjE2OTQ4QjMxNjA5MjQwMDAxMTM	2024-09-16 16:00:05.673314	\N	f	\N
1154	2024-09-16 15:45:30.517411	2024-09-16 15:45:30.517431	ACC_66E17616948B3	ACC_66E17616948B3	200	\N	REF13090143	PAY160924000114	CFA	GABON	AGENT 1	UTVZO	\N	\N	\N	Free info	ACC_66E17616948B3	PENDING	\N	\N	PAYMENT	CUSTOMER	f	f	WEB	\N	application/json	\N	https://bakoai.pro/testcb/getIt.php	QUNDXzY2RTE3NjE2OTQ4QjMxNjA5MjQwMDAxMTQ	2024-09-16 16:00:30.514874	\N	f	\N
1202	2024-09-24 13:46:59.40433	2024-09-24 13:46:59.404382	ACC_66EAAF7501D5B	ACC_66EAAF7501D5B	200	074416546	REF13090143	PAY240924000115	CFA	GABON	AGENT 1	UTVZO	\N	\N	\N	Free info	ACC_66EAAF7501D5B	PENDING	\N	UBA	PAYMENT	CUSTOMER	f	f	VISA_MASTERCARD	\N	application/json	\N	http://192.168.10.5/amc/callback	QUNDXzY2RUFBRjc1MDFENUIyNDA5MjQwMDAxMTU	2024-09-24 14:01:59.39904	\N	f	\N
1203	2024-09-24 13:49:42.41397	2024-09-24 13:49:42.413993	ACC_66EAAF7501D5B	ACC_66EAAF7501D5B	100	074416546	REF13090144	PAY240924000116	CFA	GABON	AGENT 1	UTVZO	\N	\N	\N	Free info	ACC_66EAAF7501D5B	PENDING	\N	UBA	PAYMENT	CUSTOMER	f	f	VISA_MASTERCARD	\N	application/json	\N	http://192.168.10.5/amc/callback	QUNDXzY2RUFBRjc1MDFENUIyNDA5MjQwMDAxMTY	2024-09-24 14:04:42.411474	\N	f	\N
1204	2024-09-24 14:15:08.953813	2024-09-24 14:15:08.953836	ACC_66EAAF7501D5B	ACC_66EAAF7501D5B	10000	074416546	REF13090146	PAY240924000117	CFA	GABON	AGENT 1	UTVZO	\N	\N	\N	Free info	ACC_66EAAF7501D5B	PENDING	\N	UBA	PAYMENT	CUSTOMER	f	f	VISA_MASTERCARD	\N	application/json	\N	http://192.168.10.5/amc/callback	QUNDXzY2RUFBRjc1MDFENUIyNDA5MjQwMDAxMTc	2024-09-24 14:30:08.950768	\N	f	\N
1205	2024-09-24 14:38:08.637652	2024-09-24 14:38:08.637714	ACC_66EAAF7501D5B	ACC_66EAAF7501D5B	10000	074416546	REF13090147	PAY240924000118	CFA	GABON	AGENT 1	UTVZO	\N	\N	\N	Free info	ACC_66EAAF7501D5B	PENDING	\N	UBA	PAYMENT	CUSTOMER	f	f	VISA_MASTERCARD	\N	application/json	\N	http://192.168.10.5/amc/callback	QUNDXzY2RUFBRjc1MDFENUIyNDA5MjQwMDAxMTg	2024-09-24 14:53:08.629881	\N	f	\N
1206	2024-09-24 14:42:11.668528	2024-09-24 14:42:11.668552	ACC_66EAAF7501D5B	ACC_66EAAF7501D5B	10000	074416546	REF13090147	PAY240924000119	CFA	GABON	AGENT 1	UTVZO	\N	\N	\N	Free info	ACC_66EAAF7501D5B	PENDING	\N	UBA	PAYMENT	CUSTOMER	f	f	VISA_MASTERCARD	\N	application/json	\N	http://192.168.10.5/amc/callback	QUNDXzY2RUFBRjc1MDFENUIyNDA5MjQwMDAxMTk	2024-09-24 14:57:11.665916	\N	f	\N
1207	2024-09-24 14:52:20.48484	2024-09-24 14:55:13.836428	ACC_66EAAF7501D5B	ACC_66EAAF7501D5B	10000	074416546	REF13090148	PAY240924000120	CFA	GABON	AGENT 1	UTVZO	\N	\N	\N	Free info	ACC_66EAAF7501D5B	FAILED	\N	UBA	PAYMENT	CUSTOMER	f	f	VISA_MASTERCARD	\N	application/json	\N	http://192.168.10.5/amc/callback	QUNDXzY2RUFBRjc1MDFENUIyNDA5MjQwMDAxMjA	2024-09-24 15:07:20.481313	\N	f	\N
1208	2024-09-24 15:29:19.172123	2024-09-24 15:32:35.346363	ACC_66EAAF7501D5B	ACC_66EAAF7501D5B	10000	074416546	REF13090150	PAY240924000121	CFA	GABON	AGENT 1	UTVZO	\N	\N	\N	Free info	ACC_66EAAF7501D5B	FAILED	\N	UBA	PAYMENT	CUSTOMER	f	f	VISA_MASTERCARD	\N	application/json	\N	http://192.168.10.5/amc/callback	QUNDXzY2RUFBRjc1MDFENUIyNDA5MjQwMDAxMjE	2024-09-24 15:44:19.160041	6DEDD	f	0HQLZ
1252	2024-09-24 15:37:33.150004	2024-09-24 15:39:13.874663	ACC_66EAAF7501D5B	ACC_66EAAF7501D5B	10000	074416546	REF13090151	PAY240924000122	CFA	GABON	AGENT 1	UTVZO	\N	\N	\N	Free info	ACC_66EAAF7501D5B	FAILED	\N	UBA	PAYMENT	CUSTOMER	f	f	VISA_MASTERCARD	\N	application/json	\N	http://192.168.10.5/amc/callback	QUNDXzY2RUFBRjc1MDFENUIyNDA5MjQwMDAxMjI	2024-09-24 15:52:33.127254	6DEDD	f	0HQLZ
\.


--
-- Data for Name: type_transactions; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.type_transactions (id, uuid, name, active, created_at, updated_at) FROM stdin;
1	6d25749f-3d54-30fe-a235-90fd8d3ce70a	PAYMENT	t	2024-09-11 11:36:28	2024-09-11 11:36:28
2	a4e7eaca-28e0-3576-aebc-1aede5f79269	GIVE_CHANGE	t	2024-09-11 11:36:28	2024-09-11 11:36:28
\.


--
-- Data for Name: urls; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.urls (id, code, type, value, active, merchant_account_id, created_at, updated_at, uuid) FROM stdin;
4	0HQLZ	redirection	https://google.com	t	2	2024-09-16 12:19:53	2024-09-16 12:19:53	9d05e00d-c5cb-483b-9f33-de48ee5ec314
5	6DEDD	redirection	https://facebook.com	t	2	2024-09-16 12:20:01	2024-09-16 12:20:01	9d05e019-2705-4a1d-b07d-74fcd74a0cdd
3	UTVZO	callback	http://192.168.10.5/amc/callback	t	2	2024-09-16 12:19:46	2024-09-18 10:33:57	9d05e001-fb50-43b2-ade2-158e1cf2b77a
1	7DPKT	callback	https://pvitservice.com/reponse-pvit-demande	t	3	2024-09-12 09:48:52	2024-09-19 15:09:51	9cfd9e1c-0414-43cd-90ff-42addb8b4a11
2	WLUIZ	redirection	https://pvitservice.com/reponse-pvit-demande	t	3	2024-09-12 10:09:36	2024-09-19 15:10:09	9cfda585-4ce9-4de0-9a15-75a0fd2451c6
6	20CN5	redirection	http://locahost:8080/dd/redirect0	t	5	2024-09-20 11:08:06	2024-09-20 11:09:20	9d0dd250-18bc-47d6-9e4b-20ffec380d96
7	5Y9TI	callback	http://locahost:8080/dd/callback0	t	5	2024-09-20 11:08:36	2024-09-20 11:09:38	9d0dd27e-8dc6-4e8c-8772-cc06f9961ca2
8	OMYBI	callback	https://www.xucuhi.com.au	t	1	2024-09-25 22:16:48	2024-09-25 22:16:48	9d18d061-3194-4879-9031-50f964e6cac7
\.


--
-- Data for Name: users; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.users (id, firstname, lastname, email, phone, email_verified_at, password, active, remember_token, created_at, updated_at, uuid, parent_id) FROM stdin;
3	Giovanni Ange Ivane	AYIMAMBENWE	gioayima@gmail.com	074416546	2024-09-11 11:50:52	$2y$12$rMVhwgd2g1FGKC8e2.R7auNMKTEmmEn4G1R.cL4yVzVu/ask/EyN6	t	\N	2024-09-11 11:50:21	2024-09-11 11:51:02	9cfbc691-05d7-4f50-97b7-70889770d2cf	\N
4	g	gede	gedeongoh@gmail.com	075772768	2024-09-11 15:10:53	$2y$12$wb5RouVf1sq3erVjXbgNeepv1v972a76GzQtUywkGzYoraS9.PNVC	t	\N	2024-09-11 15:10:17	2024-09-11 15:11:08	9cfc0e11-8cd1-4845-a596-9e22299d7d80	\N
1	Admin	Admin	admin@gmail.com	074464122	\N	$2y$12$xDc7tWr00z4SLRbOtIVmPuPAhfyShStsDOLDqsq0G3lHT8R5Ou6q2	t	\N	2024-09-11 11:36:28	2024-09-11 11:36:28	9cfbc19a-9107-4f3c-83a4-68ddab4d0278	\N
6	BABA	ALI	messasseipedo-2278@yopmail.com	074907607	2024-09-20 09:28:51	$2y$12$cYJV28cUP7ikNCgOiwa0L.nnKra3MuXNg6mYR/mog3ccJ64WL1iN2	t	\N	2024-09-20 09:27:01	2024-09-20 09:29:01	9d0dae2a-974f-4cb6-b4cc-7388ba683d6e	\N
5	Klavan	IBN	khaledouroakpo@gmail.com	074464125	2024-09-20 08:07:57	$2y$12$V8CnTwEkU6i86qNtQGQ/deMMgowMzGAO8dh6pXUD5ZFIWQoDKLGWy	t	\N	2024-09-20 08:05:49	2024-09-24 15:49:32	9d0d9120-9eb9-44c9-8cb2-0532df24c243	\N
2	Khaled	OURO-AKPO	khaled.ouro@bakoai.pro	062380452	2024-09-11 11:45:44	$2y$12$hsLS1mMKIAsTO/6z4ZTyj.Fwwf1pc./UMT5k1RqujbK4j4tNORQTe	t	\N	2024-09-11 11:45:12	2024-09-26 00:52:35	9cfbc4b9-e085-4208-a155-8aced7755eeb	\N
\.


--
-- Data for Name: verification_codes; Type: TABLE DATA; Schema: public; Owner: bakoai_user
--

COPY public.verification_codes (id, uuid, code, expires_at, user_id, deleted_at, created_at, updated_at) FROM stdin;
1	9cfbc4b9-e353-4601-a132-e4e409c277e2	882827	1726052112	2	\N	2024-09-11 11:45:12	2024-09-11 11:45:12
2	9cfbc691-069b-468a-81fb-7eeb8d38fadc	995274	1726052421	3	\N	2024-09-11 11:50:21	2024-09-11 11:50:21
3	9cfc0e11-8dbb-43c2-bc79-779313dd3252	607911	1726064417	4	\N	2024-09-11 15:10:17	2024-09-11 15:10:17
4	9d0d9120-a1be-449f-a225-19249efb13fc	400311	1726816549	5	\N	2024-09-20 08:05:49	2024-09-20 08:05:49
5	9d0d917c-a566-4b31-a9e8-89b8222880b4	714910	1726816610	5	\N	2024-09-20 08:06:50	2024-09-20 08:06:50
6	9d0dae2a-9830-40d0-9f33-487184669db5	748215	1726821421	6	\N	2024-09-20 09:27:01	2024-09-20 09:27:01
7	9d0dae84-2620-4ee2-9ba4-b944bcf8a281	458235	1726821480	6	\N	2024-09-20 09:28:00	2024-09-20 09:28:00
8	9d16421b-40e9-4eb1-9c61-bb6e8346ef5d	981774	1727189839	5	\N	2024-09-24 15:47:19	2024-09-24 15:47:19
9	9d16422e-decc-4745-bfde-fab4ee8bb605	568892	1727189852	5	\N	2024-09-24 15:47:32	2024-09-24 15:47:32
\.


--
-- Name: api_merchant_account_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.api_merchant_account_id_seq', 56, true);


--
-- Name: apis_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.apis_id_seq', 4, true);


--
-- Name: cities_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.cities_id_seq', 37, true);


--
-- Name: countries_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.countries_id_seq', 3, true);


--
-- Name: failed_jobs_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.failed_jobs_id_seq', 1, false);


--
-- Name: fee_schedules_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.fee_schedules_id_seq', 4, true);


--
-- Name: industry_sectors_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.industry_sectors_id_seq', 32, true);


--
-- Name: ip_addresses_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.ip_addresses_id_seq', 3, true);


--
-- Name: jobs_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.jobs_id_seq', 6, true);


--
-- Name: media_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.media_id_seq', 13, true);


--
-- Name: media_types_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.media_types_id_seq', 3, true);


--
-- Name: merchant_account_service_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.merchant_account_service_id_seq', 1, false);


--
-- Name: merchant_accounts_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.merchant_accounts_id_seq', 5, true);


--
-- Name: migrations_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.migrations_id_seq', 109, true);


--
-- Name: operation_account_test_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.operation_account_test_id_seq', 1, false);


--
-- Name: operation_account_type_transaction_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.operation_account_type_transaction_id_seq', 34, true);


--
-- Name: operation_accounts_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.operation_accounts_id_seq', 8, true);


--
-- Name: operator_service_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.operator_service_id_seq', 7, true);


--
-- Name: operator_type_transaction_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.operator_type_transaction_id_seq', 5, true);


--
-- Name: operators_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.operators_id_seq', 3, true);


--
-- Name: permissions_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.permissions_id_seq', 1, false);


--
-- Name: personal_access_tokens_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.personal_access_tokens_id_seq', 57, true);


--
-- Name: profile_validations_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.profile_validations_id_seq', 5, true);


--
-- Name: repatriation_account_types_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.repatriation_account_types_id_seq', 1, true);


--
-- Name: repatriation_accounts_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.repatriation_accounts_id_seq', 1, true);


--
-- Name: repatriation_fee_schedules_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.repatriation_fee_schedules_id_seq', 5, true);


--
-- Name: repatriation_operations_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.repatriation_operations_id_seq', 4, true);


--
-- Name: repatriation_operators_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.repatriation_operators_id_seq', 3, true);


--
-- Name: repatriation_ref_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.repatriation_ref_seq', 29, true);


--
-- Name: repatriation_requests_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.repatriation_requests_id_seq', 1, false);


--
-- Name: repatriation_transactions_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.repatriation_transactions_id_seq', 10, true);


--
-- Name: roles_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.roles_id_seq', 1, false);


--
-- Name: services_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.services_id_seq', 4, true);


--
-- Name: tbl_transaction_event_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.tbl_transaction_event_seq', 51, true);


--
-- Name: tests_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.tests_id_seq', 2, true);


--
-- Name: transaction_event_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.transaction_event_id_seq', 1, false);


--
-- Name: transaction_event_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.transaction_event_seq', 2401, true);


--
-- Name: transaction_history_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.transaction_history_id_seq', 1, false);


--
-- Name: transaction_history_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.transaction_history_seq', 1, false);


--
-- Name: transaction_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.transaction_id_seq', 1, false);


--
-- Name: transaction_ref_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.transaction_ref_seq', 364, true);


--
-- Name: transaction_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.transaction_seq', 751, true);


--
-- Name: transaction_test_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.transaction_test_id_seq', 1, false);


--
-- Name: transaction_test_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.transaction_test_seq', 1651, true);


--
-- Name: transaction_url_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.transaction_url_id_seq', 1, false);


--
-- Name: transaction_url_ref_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.transaction_url_ref_seq', 122, true);


--
-- Name: transaction_url_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.transaction_url_seq', 1301, true);


--
-- Name: type_transactions_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.type_transactions_id_seq', 2, true);


--
-- Name: urls_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.urls_id_seq', 8, true);


--
-- Name: users_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.users_id_seq', 6, true);


--
-- Name: verification_codes_id_seq; Type: SEQUENCE SET; Schema: public; Owner: bakoai_user
--

SELECT pg_catalog.setval('public.verification_codes_id_seq', 9, true);


--
-- Name: api_merchant_account api_merchant_account_api_id_merchant_account_id_environment_uni; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.api_merchant_account
    ADD CONSTRAINT api_merchant_account_api_id_merchant_account_id_environment_uni UNIQUE (api_id, merchant_account_id, environment);


--
-- Name: api_merchant_account api_merchant_account_code_url_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.api_merchant_account
    ADD CONSTRAINT api_merchant_account_code_url_unique UNIQUE (code_url);


--
-- Name: api_merchant_account api_merchant_account_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.api_merchant_account
    ADD CONSTRAINT api_merchant_account_pkey PRIMARY KEY (id);


--
-- Name: apis apis_name_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.apis
    ADD CONSTRAINT apis_name_unique UNIQUE (name);


--
-- Name: apis apis_order_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.apis
    ADD CONSTRAINT apis_order_unique UNIQUE ("order");


--
-- Name: apis apis_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.apis
    ADD CONSTRAINT apis_pkey PRIMARY KEY (id);


--
-- Name: cache_locks cache_locks_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.cache_locks
    ADD CONSTRAINT cache_locks_pkey PRIMARY KEY (key);


--
-- Name: cache cache_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.cache
    ADD CONSTRAINT cache_pkey PRIMARY KEY (key);


--
-- Name: callback callback_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.callback
    ADD CONSTRAINT callback_pkey PRIMARY KEY (id);


--
-- Name: cities cities_name_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.cities
    ADD CONSTRAINT cities_name_unique UNIQUE (name);


--
-- Name: cities cities_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.cities
    ADD CONSTRAINT cities_pkey PRIMARY KEY (id);


--
-- Name: cities cities_uuid_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.cities
    ADD CONSTRAINT cities_uuid_unique UNIQUE (uuid);


--
-- Name: countries countries_iso_code_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.countries
    ADD CONSTRAINT countries_iso_code_unique UNIQUE (iso_code);


--
-- Name: countries countries_name_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.countries
    ADD CONSTRAINT countries_name_unique UNIQUE (name);


--
-- Name: countries countries_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.countries
    ADD CONSTRAINT countries_pkey PRIMARY KEY (id);


--
-- Name: countries countries_uuid_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.countries
    ADD CONSTRAINT countries_uuid_unique UNIQUE (uuid);


--
-- Name: failed_jobs failed_jobs_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.failed_jobs
    ADD CONSTRAINT failed_jobs_pkey PRIMARY KEY (id);


--
-- Name: failed_jobs failed_jobs_uuid_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.failed_jobs
    ADD CONSTRAINT failed_jobs_uuid_unique UNIQUE (uuid);


--
-- Name: fee_schedules fee_schedules_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.fee_schedules
    ADD CONSTRAINT fee_schedules_pkey PRIMARY KEY (id);


--
-- Name: industry_sectors industry_sectors_name_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.industry_sectors
    ADD CONSTRAINT industry_sectors_name_unique UNIQUE (name);


--
-- Name: industry_sectors industry_sectors_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.industry_sectors
    ADD CONSTRAINT industry_sectors_pkey PRIMARY KEY (id);


--
-- Name: industry_sectors industry_sectors_uuid_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.industry_sectors
    ADD CONSTRAINT industry_sectors_uuid_unique UNIQUE (uuid);


--
-- Name: ip_addresses ip_addresses_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.ip_addresses
    ADD CONSTRAINT ip_addresses_pkey PRIMARY KEY (id);


--
-- Name: ip_addresses ip_addresses_uuid_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.ip_addresses
    ADD CONSTRAINT ip_addresses_uuid_unique UNIQUE (uuid);


--
-- Name: job_batches job_batches_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.job_batches
    ADD CONSTRAINT job_batches_pkey PRIMARY KEY (id);


--
-- Name: jobs jobs_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.jobs
    ADD CONSTRAINT jobs_pkey PRIMARY KEY (id);


--
-- Name: media media_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.media
    ADD CONSTRAINT media_pkey PRIMARY KEY (id);


--
-- Name: media_types media_types_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.media_types
    ADD CONSTRAINT media_types_pkey PRIMARY KEY (id);


--
-- Name: media_types media_types_uuid_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.media_types
    ADD CONSTRAINT media_types_uuid_unique UNIQUE (uuid);


--
-- Name: media media_uuid_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.media
    ADD CONSTRAINT media_uuid_unique UNIQUE (uuid);


--
-- Name: merchant_account_service merchant_account_service_merchant_account_id_service_id_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.merchant_account_service
    ADD CONSTRAINT merchant_account_service_merchant_account_id_service_id_unique UNIQUE (merchant_account_id, service_id);


--
-- Name: merchant_account_service merchant_account_service_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.merchant_account_service
    ADD CONSTRAINT merchant_account_service_pkey PRIMARY KEY (id);


--
-- Name: merchant_accounts merchant_accounts_owner_id_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.merchant_accounts
    ADD CONSTRAINT merchant_accounts_owner_id_unique UNIQUE (owner_id);


--
-- Name: merchant_accounts merchant_accounts_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.merchant_accounts
    ADD CONSTRAINT merchant_accounts_pkey PRIMARY KEY (id);


--
-- Name: merchant_accounts merchant_accounts_slug_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.merchant_accounts
    ADD CONSTRAINT merchant_accounts_slug_unique UNIQUE (slug);


--
-- Name: migrations migrations_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.migrations
    ADD CONSTRAINT migrations_pkey PRIMARY KEY (id);


--
-- Name: model_has_permissions model_has_permissions_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.model_has_permissions
    ADD CONSTRAINT model_has_permissions_pkey PRIMARY KEY (permission_id, model_id, model_type);


--
-- Name: model_has_roles model_has_roles_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.model_has_roles
    ADD CONSTRAINT model_has_roles_pkey PRIMARY KEY (role_id, model_id, model_type);


--
-- Name: operation_account_test operation_account_test_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operation_account_test
    ADD CONSTRAINT operation_account_test_pkey PRIMARY KEY (id);


--
-- Name: operation_account_type_transaction operation_account_type_transaction_operation_account_id_operato; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operation_account_type_transaction
    ADD CONSTRAINT operation_account_type_transaction_operation_account_id_operato UNIQUE (operation_account_id, operator_type_transaction_id);


--
-- Name: operation_account_type_transaction operation_account_type_transaction_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operation_account_type_transaction
    ADD CONSTRAINT operation_account_type_transaction_pkey PRIMARY KEY (id);


--
-- Name: operation_accounts operation_accounts_code_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operation_accounts
    ADD CONSTRAINT operation_accounts_code_unique UNIQUE (code);


--
-- Name: operation_accounts operation_accounts_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operation_accounts
    ADD CONSTRAINT operation_accounts_pkey PRIMARY KEY (id);


--
-- Name: operator_fee_schedules operator_fee_schedules_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.operator_fee_schedules
    ADD CONSTRAINT operator_fee_schedules_pkey PRIMARY KEY (id);


--
-- Name: operator_service operator_service_operator_id_service_id_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operator_service
    ADD CONSTRAINT operator_service_operator_id_service_id_unique UNIQUE (operator_id, service_id);


--
-- Name: operator_service operator_service_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operator_service
    ADD CONSTRAINT operator_service_pkey PRIMARY KEY (id);


--
-- Name: operator_type_transaction operator_type_transaction_operator_id_type_transaction_id_uniqu; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operator_type_transaction
    ADD CONSTRAINT operator_type_transaction_operator_id_type_transaction_id_uniqu UNIQUE (operator_id, type_transaction_id);


--
-- Name: operator_type_transaction operator_type_transaction_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operator_type_transaction
    ADD CONSTRAINT operator_type_transaction_pkey PRIMARY KEY (id);


--
-- Name: operators operators_name_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operators
    ADD CONSTRAINT operators_name_unique UNIQUE (name);


--
-- Name: operators operators_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operators
    ADD CONSTRAINT operators_pkey PRIMARY KEY (id);


--
-- Name: operators operators_slug_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operators
    ADD CONSTRAINT operators_slug_unique UNIQUE (slug);


--
-- Name: operators operators_uuid_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operators
    ADD CONSTRAINT operators_uuid_unique UNIQUE (uuid);


--
-- Name: password_reset_tokens password_reset_tokens_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.password_reset_tokens
    ADD CONSTRAINT password_reset_tokens_pkey PRIMARY KEY (email);


--
-- Name: permissions permissions_name_guard_name_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.permissions
    ADD CONSTRAINT permissions_name_guard_name_unique UNIQUE (name, guard_name);


--
-- Name: permissions permissions_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.permissions
    ADD CONSTRAINT permissions_pkey PRIMARY KEY (id);


--
-- Name: personal_access_tokens personal_access_tokens_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.personal_access_tokens
    ADD CONSTRAINT personal_access_tokens_pkey PRIMARY KEY (id);


--
-- Name: personal_access_tokens personal_access_tokens_token_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.personal_access_tokens
    ADD CONSTRAINT personal_access_tokens_token_unique UNIQUE (token);


--
-- Name: profile_validations profile_validations_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.profile_validations
    ADD CONSTRAINT profile_validations_pkey PRIMARY KEY (id);


--
-- Name: repatriation_account_types repatriation_account_types_name_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_account_types
    ADD CONSTRAINT repatriation_account_types_name_unique UNIQUE (name);


--
-- Name: repatriation_account_types repatriation_account_types_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_account_types
    ADD CONSTRAINT repatriation_account_types_pkey PRIMARY KEY (id);


--
-- Name: repatriation_account_types repatriation_account_types_uuid_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_account_types
    ADD CONSTRAINT repatriation_account_types_uuid_unique UNIQUE (uuid);


--
-- Name: repatriation_accounts repatriation_accounts_code_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_accounts
    ADD CONSTRAINT repatriation_accounts_code_unique UNIQUE (code);


--
-- Name: repatriation_accounts repatriation_accounts_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_accounts
    ADD CONSTRAINT repatriation_accounts_pkey PRIMARY KEY (id);


--
-- Name: repatriation_fee_schedules repatriation_fee_schedules_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_fee_schedules
    ADD CONSTRAINT repatriation_fee_schedules_pkey PRIMARY KEY (id);


--
-- Name: repatriation_operations repatriation_operations_code_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_operations
    ADD CONSTRAINT repatriation_operations_code_unique UNIQUE (code);


--
-- Name: repatriation_operations repatriation_operations_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_operations
    ADD CONSTRAINT repatriation_operations_pkey PRIMARY KEY (id);


--
-- Name: repatriation_operators repatriation_operators_name_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_operators
    ADD CONSTRAINT repatriation_operators_name_unique UNIQUE (name);


--
-- Name: repatriation_operators repatriation_operators_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_operators
    ADD CONSTRAINT repatriation_operators_pkey PRIMARY KEY (id);


--
-- Name: repatriation_requests repatriation_requests_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_requests
    ADD CONSTRAINT repatriation_requests_pkey PRIMARY KEY (id);


--
-- Name: repatriation_requests repatriation_requests_reference_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_requests
    ADD CONSTRAINT repatriation_requests_reference_unique UNIQUE (reference);


--
-- Name: repatriation_requests repatriation_requests_uuid_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_requests
    ADD CONSTRAINT repatriation_requests_uuid_unique UNIQUE (uuid);


--
-- Name: repatriation_transactions repatriation_transactions_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_transactions
    ADD CONSTRAINT repatriation_transactions_pkey PRIMARY KEY (id);


--
-- Name: role_has_permissions role_has_permissions_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.role_has_permissions
    ADD CONSTRAINT role_has_permissions_pkey PRIMARY KEY (permission_id, role_id);


--
-- Name: roles roles_name_guard_name_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.roles
    ADD CONSTRAINT roles_name_guard_name_unique UNIQUE (name, guard_name);


--
-- Name: roles roles_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.roles
    ADD CONSTRAINT roles_pkey PRIMARY KEY (id);


--
-- Name: services services_name_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.services
    ADD CONSTRAINT services_name_unique UNIQUE (name);


--
-- Name: services services_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.services
    ADD CONSTRAINT services_pkey PRIMARY KEY (id);


--
-- Name: services services_uuid_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.services
    ADD CONSTRAINT services_uuid_unique UNIQUE (uuid);


--
-- Name: sessions sessions_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.sessions
    ADD CONSTRAINT sessions_pkey PRIMARY KEY (id);


--
-- Name: tests tests_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.tests
    ADD CONSTRAINT tests_pkey PRIMARY KEY (id);


--
-- Name: tests tests_uuid_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.tests
    ADD CONSTRAINT tests_uuid_unique UNIQUE (uuid);


--
-- Name: transaction_event transaction_event_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.transaction_event
    ADD CONSTRAINT transaction_event_pkey PRIMARY KEY (id);


--
-- Name: transaction_history transaction_history_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.transaction_history
    ADD CONSTRAINT transaction_history_pkey PRIMARY KEY (id);


--
-- Name: transaction transaction_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.transaction
    ADD CONSTRAINT transaction_pkey PRIMARY KEY (id);


--
-- Name: transaction_test transaction_test_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.transaction_test
    ADD CONSTRAINT transaction_test_pkey PRIMARY KEY (id);


--
-- Name: transaction_url transaction_url_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.transaction_url
    ADD CONSTRAINT transaction_url_pkey PRIMARY KEY (id);


--
-- Name: type_transactions type_transactions_name_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.type_transactions
    ADD CONSTRAINT type_transactions_name_unique UNIQUE (name);


--
-- Name: type_transactions type_transactions_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.type_transactions
    ADD CONSTRAINT type_transactions_pkey PRIMARY KEY (id);


--
-- Name: type_transactions type_transactions_uuid_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.type_transactions
    ADD CONSTRAINT type_transactions_uuid_unique UNIQUE (uuid);


--
-- Name: urls urls_code_merchant_account_id_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.urls
    ADD CONSTRAINT urls_code_merchant_account_id_unique UNIQUE (code, merchant_account_id);


--
-- Name: urls urls_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.urls
    ADD CONSTRAINT urls_pkey PRIMARY KEY (id);


--
-- Name: urls urls_uuid_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.urls
    ADD CONSTRAINT urls_uuid_unique UNIQUE (uuid);


--
-- Name: users users_email_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT users_email_unique UNIQUE (email);


--
-- Name: users users_phone_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT users_phone_unique UNIQUE (phone);


--
-- Name: users users_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT users_pkey PRIMARY KEY (id);


--
-- Name: users users_uuid_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT users_uuid_unique UNIQUE (uuid);


--
-- Name: verification_codes verification_codes_pkey; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.verification_codes
    ADD CONSTRAINT verification_codes_pkey PRIMARY KEY (id);


--
-- Name: verification_codes verification_codes_uuid_unique; Type: CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.verification_codes
    ADD CONSTRAINT verification_codes_uuid_unique UNIQUE (uuid);


--
-- Name: jobs_queue_index; Type: INDEX; Schema: public; Owner: bakoai_user
--

CREATE INDEX jobs_queue_index ON public.jobs USING btree (queue);


--
-- Name: media_model_type_model_id_index; Type: INDEX; Schema: public; Owner: bakoai_user
--

CREATE INDEX media_model_type_model_id_index ON public.media USING btree (model_type, model_id);


--
-- Name: media_order_column_index; Type: INDEX; Schema: public; Owner: bakoai_user
--

CREATE INDEX media_order_column_index ON public.media USING btree (order_column);


--
-- Name: model_has_permissions_model_id_model_type_index; Type: INDEX; Schema: public; Owner: bakoai_user
--

CREATE INDEX model_has_permissions_model_id_model_type_index ON public.model_has_permissions USING btree (model_id, model_type);


--
-- Name: model_has_roles_model_id_model_type_index; Type: INDEX; Schema: public; Owner: bakoai_user
--

CREATE INDEX model_has_roles_model_id_model_type_index ON public.model_has_roles USING btree (model_id, model_type);


--
-- Name: personal_access_tokens_tokenable_type_tokenable_id_index; Type: INDEX; Schema: public; Owner: bakoai_user
--

CREATE INDEX personal_access_tokens_tokenable_type_tokenable_id_index ON public.personal_access_tokens USING btree (tokenable_type, tokenable_id);


--
-- Name: sessions_last_activity_index; Type: INDEX; Schema: public; Owner: bakoai_user
--

CREATE INDEX sessions_last_activity_index ON public.sessions USING btree (last_activity);


--
-- Name: sessions_user_id_index; Type: INDEX; Schema: public; Owner: bakoai_user
--

CREATE INDEX sessions_user_id_index ON public.sessions USING btree (user_id);


--
-- Name: api_merchant_account api_merchant_account_api_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.api_merchant_account
    ADD CONSTRAINT api_merchant_account_api_id_foreign FOREIGN KEY (api_id) REFERENCES public.apis(id);


--
-- Name: api_merchant_account api_merchant_account_merchant_account_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.api_merchant_account
    ADD CONSTRAINT api_merchant_account_merchant_account_id_foreign FOREIGN KEY (merchant_account_id) REFERENCES public.merchant_accounts(id);


--
-- Name: cities cities_country_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.cities
    ADD CONSTRAINT cities_country_id_foreign FOREIGN KEY (country_id) REFERENCES public.countries(id);


--
-- Name: fee_schedules fee_schedules_operation_account_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.fee_schedules
    ADD CONSTRAINT fee_schedules_operation_account_id_foreign FOREIGN KEY (operation_account_id) REFERENCES public.operation_accounts(id);


--
-- Name: fee_schedules fee_schedules_operator_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.fee_schedules
    ADD CONSTRAINT fee_schedules_operator_id_foreign FOREIGN KEY (operator_id) REFERENCES public.operators(id);


--
-- Name: fee_schedules fee_schedules_repatriation_account_type_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.fee_schedules
    ADD CONSTRAINT fee_schedules_repatriation_account_type_id_foreign FOREIGN KEY (repatriation_account_type_id) REFERENCES public.repatriation_account_types(id);


--
-- Name: fee_schedules fee_schedules_type_transaction_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.fee_schedules
    ADD CONSTRAINT fee_schedules_type_transaction_id_foreign FOREIGN KEY (type_transaction_id) REFERENCES public.type_transactions(id);


--
-- Name: repatriation_transactions fk8xn3shmors7hl5vop2qexoe3y; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_transactions
    ADD CONSTRAINT fk8xn3shmors7hl5vop2qexoe3y FOREIGN KEY (repatriation_account_id) REFERENCES public.repatriation_accounts(id);


--
-- Name: transaction fk_transaction_account_operation; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.transaction
    ADD CONSTRAINT fk_transaction_account_operation FOREIGN KEY (account_operation_id) REFERENCES public.operation_accounts(id);


--
-- Name: transaction_event fk_transaction_event_account_operation; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.transaction_event
    ADD CONSTRAINT fk_transaction_event_account_operation FOREIGN KEY (account_operation_id) REFERENCES public.operation_accounts(id);


--
-- Name: transaction_history fk_transaction_history_account_operation; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.transaction_history
    ADD CONSTRAINT fk_transaction_history_account_operation FOREIGN KEY (account_operation_id) REFERENCES public.operation_accounts(id);


--
-- Name: transaction_test fk_transaction_test_account_operation; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.transaction_test
    ADD CONSTRAINT fk_transaction_test_account_operation FOREIGN KEY (account_operation_id) REFERENCES public.operation_accounts(id);


--
-- Name: transaction_url fk_transaction_url_account_operation; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.transaction_url
    ADD CONSTRAINT fk_transaction_url_account_operation FOREIGN KEY (account_operation_id) REFERENCES public.operation_accounts(id);


--
-- Name: ip_addresses ip_addresses_merchant_account_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.ip_addresses
    ADD CONSTRAINT ip_addresses_merchant_account_id_foreign FOREIGN KEY (merchant_account_id) REFERENCES public.merchant_accounts(id);


--
-- Name: ip_addresses ip_addresses_operator_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.ip_addresses
    ADD CONSTRAINT ip_addresses_operator_id_foreign FOREIGN KEY (operator_id) REFERENCES public.operators(id);


--
-- Name: merchant_account_service merchant_account_service_merchant_account_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.merchant_account_service
    ADD CONSTRAINT merchant_account_service_merchant_account_id_foreign FOREIGN KEY (merchant_account_id) REFERENCES public.merchant_accounts(id);


--
-- Name: merchant_account_service merchant_account_service_service_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.merchant_account_service
    ADD CONSTRAINT merchant_account_service_service_id_foreign FOREIGN KEY (service_id) REFERENCES public.services(id);


--
-- Name: merchant_accounts merchant_accounts_city_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.merchant_accounts
    ADD CONSTRAINT merchant_accounts_city_id_foreign FOREIGN KEY (city_id) REFERENCES public.cities(id);


--
-- Name: merchant_accounts merchant_accounts_industry_sector_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.merchant_accounts
    ADD CONSTRAINT merchant_accounts_industry_sector_id_foreign FOREIGN KEY (industry_sector_id) REFERENCES public.industry_sectors(id);


--
-- Name: merchant_accounts merchant_accounts_owner_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.merchant_accounts
    ADD CONSTRAINT merchant_accounts_owner_id_foreign FOREIGN KEY (owner_id) REFERENCES public.users(id);


--
-- Name: model_has_permissions model_has_permissions_permission_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.model_has_permissions
    ADD CONSTRAINT model_has_permissions_permission_id_foreign FOREIGN KEY (permission_id) REFERENCES public.permissions(id) ON DELETE CASCADE;


--
-- Name: model_has_roles model_has_roles_role_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.model_has_roles
    ADD CONSTRAINT model_has_roles_role_id_foreign FOREIGN KEY (role_id) REFERENCES public.roles(id) ON DELETE CASCADE;


--
-- Name: operation_account_test operation_account_test_operation_account_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operation_account_test
    ADD CONSTRAINT operation_account_test_operation_account_id_foreign FOREIGN KEY (operation_account_id) REFERENCES public.operation_accounts(id);


--
-- Name: operation_account_test operation_account_test_test_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operation_account_test
    ADD CONSTRAINT operation_account_test_test_id_foreign FOREIGN KEY (test_id) REFERENCES public.tests(id);


--
-- Name: operation_account_type_transaction operation_account_type_transaction_operation_account_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operation_account_type_transaction
    ADD CONSTRAINT operation_account_type_transaction_operation_account_id_foreign FOREIGN KEY (operation_account_id) REFERENCES public.operation_accounts(id);


--
-- Name: operation_account_type_transaction operation_account_type_transaction_operator_type_transaction_id; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operation_account_type_transaction
    ADD CONSTRAINT operation_account_type_transaction_operator_type_transaction_id FOREIGN KEY (operator_type_transaction_id) REFERENCES public.operator_type_transaction(id);


--
-- Name: operation_accounts operation_accounts_merchant_account_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operation_accounts
    ADD CONSTRAINT operation_accounts_merchant_account_id_foreign FOREIGN KEY (merchant_account_id) REFERENCES public.merchant_accounts(id);


--
-- Name: operation_accounts operation_accounts_repatriation_account_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operation_accounts
    ADD CONSTRAINT operation_accounts_repatriation_account_id_foreign FOREIGN KEY (repatriation_account_id) REFERENCES public.repatriation_accounts(id);


--
-- Name: operator_service operator_service_operator_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operator_service
    ADD CONSTRAINT operator_service_operator_id_foreign FOREIGN KEY (operator_id) REFERENCES public.operators(id);


--
-- Name: operator_service operator_service_service_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operator_service
    ADD CONSTRAINT operator_service_service_id_foreign FOREIGN KEY (service_id) REFERENCES public.services(id);


--
-- Name: operator_type_transaction operator_type_transaction_operator_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operator_type_transaction
    ADD CONSTRAINT operator_type_transaction_operator_id_foreign FOREIGN KEY (operator_id) REFERENCES public.operators(id);


--
-- Name: operator_type_transaction operator_type_transaction_type_transaction_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operator_type_transaction
    ADD CONSTRAINT operator_type_transaction_type_transaction_id_foreign FOREIGN KEY (type_transaction_id) REFERENCES public.type_transactions(id);


--
-- Name: operators operators_country_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.operators
    ADD CONSTRAINT operators_country_id_foreign FOREIGN KEY (country_id) REFERENCES public.countries(id);


--
-- Name: profile_validations profile_validations_merchant_account_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.profile_validations
    ADD CONSTRAINT profile_validations_merchant_account_id_foreign FOREIGN KEY (merchant_account_id) REFERENCES public.merchant_accounts(id);


--
-- Name: repatriation_account_types repatriation_account_types_repatriation_operation_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_account_types
    ADD CONSTRAINT repatriation_account_types_repatriation_operation_id_foreign FOREIGN KEY (repatriation_operation_id) REFERENCES public.repatriation_operations(id);


--
-- Name: repatriation_account_types repatriation_account_types_repatriation_operator_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_account_types
    ADD CONSTRAINT repatriation_account_types_repatriation_operator_id_foreign FOREIGN KEY (repatriation_operator_id) REFERENCES public.repatriation_operators(id);


--
-- Name: repatriation_accounts repatriation_accounts_merchant_account_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_accounts
    ADD CONSTRAINT repatriation_accounts_merchant_account_id_foreign FOREIGN KEY (merchant_account_id) REFERENCES public.merchant_accounts(id);


--
-- Name: repatriation_accounts repatriation_accounts_repatriation_account_type_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_accounts
    ADD CONSTRAINT repatriation_accounts_repatriation_account_type_id_foreign FOREIGN KEY (repatriation_account_type_id) REFERENCES public.repatriation_account_types(id);


--
-- Name: repatriation_fee_schedules repatriation_fee_schedules_repatriation_account_type_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_fee_schedules
    ADD CONSTRAINT repatriation_fee_schedules_repatriation_account_type_id_foreign FOREIGN KEY (repatriation_account_type_id) REFERENCES public.repatriation_account_types(id);


--
-- Name: repatriation_requests repatriation_requests_operation_account_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_requests
    ADD CONSTRAINT repatriation_requests_operation_account_id_foreign FOREIGN KEY (operation_account_id) REFERENCES public.operation_accounts(id);


--
-- Name: repatriation_requests repatriation_requests_repatriation_account_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_requests
    ADD CONSTRAINT repatriation_requests_repatriation_account_id_foreign FOREIGN KEY (repatriation_account_id) REFERENCES public.repatriation_accounts(id);


--
-- Name: repatriation_transactions repatriation_transactions_repatriation_request_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.repatriation_transactions
    ADD CONSTRAINT repatriation_transactions_repatriation_request_id_foreign FOREIGN KEY (repatriation_request_id) REFERENCES public.repatriation_requests(id);


--
-- Name: role_has_permissions role_has_permissions_permission_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.role_has_permissions
    ADD CONSTRAINT role_has_permissions_permission_id_foreign FOREIGN KEY (permission_id) REFERENCES public.permissions(id) ON DELETE CASCADE;


--
-- Name: role_has_permissions role_has_permissions_role_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.role_has_permissions
    ADD CONSTRAINT role_has_permissions_role_id_foreign FOREIGN KEY (role_id) REFERENCES public.roles(id) ON DELETE CASCADE;


--
-- Name: tests tests_type_transaction_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.tests
    ADD CONSTRAINT tests_type_transaction_id_foreign FOREIGN KEY (type_transaction_id) REFERENCES public.type_transactions(id);


--
-- Name: urls urls_merchant_account_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.urls
    ADD CONSTRAINT urls_merchant_account_id_foreign FOREIGN KEY (merchant_account_id) REFERENCES public.merchant_accounts(id);


--
-- Name: users users_parent_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT users_parent_id_foreign FOREIGN KEY (parent_id) REFERENCES public.users(id);


--
-- Name: verification_codes verification_codes_user_id_foreign; Type: FK CONSTRAINT; Schema: public; Owner: bakoai_user
--

ALTER TABLE ONLY public.verification_codes
    ADD CONSTRAINT verification_codes_user_id_foreign FOREIGN KEY (user_id) REFERENCES public.users(id);


--
-- PostgreSQL database dump complete
--

