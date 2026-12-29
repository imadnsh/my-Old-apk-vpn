.class public final Lcom/google/android/gms/internal/measurement/zzajd;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll32;


# static fields
.field private static final zza:Lcom/google/android/gms/internal/measurement/zzajd;


# instance fields
.field private final zzb:Ll32;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/google/android/gms/internal/measurement/zzajd;

    invoke-direct {v0}, Lcom/google/android/gms/internal/measurement/zzajd;-><init>()V

    sput-object v0, Lcom/google/android/gms/internal/measurement/zzajd;->zza:Lcom/google/android/gms/internal/measurement/zzajd;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/google/android/gms/internal/measurement/zzajf;

    invoke-direct {v0}, Lcom/google/android/gms/internal/measurement/zzajf;-><init>()V

    new-instance v1, Lp32;

    invoke-direct {v1, v0}, Lp32;-><init>(Ljava/lang/Object;)V

    iput-object v1, p0, Lcom/google/android/gms/internal/measurement/zzajd;->zzb:Ll32;

    return-void
.end method

.method public static zza()Z
    .locals 1

    sget-object v0, Lcom/google/android/gms/internal/measurement/zzajd;->zza:Lcom/google/android/gms/internal/measurement/zzajd;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/zzajd;->zzb()Lcom/google/android/gms/internal/measurement/zzaje;

    move-result-object v0

    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/zzaje;->zza()Z

    move-result v0

    return v0
.end method


# virtual methods
.method public final bridge synthetic get()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/zzajd;->zzb()Lcom/google/android/gms/internal/measurement/zzaje;

    move-result-object v0

    return-object v0
.end method

.method public final zzb()Lcom/google/android/gms/internal/measurement/zzaje;
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/zzajd;->zzb:Ll32;

    invoke-interface {v0}, Ll32;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/measurement/zzaje;

    return-object v0
.end method
