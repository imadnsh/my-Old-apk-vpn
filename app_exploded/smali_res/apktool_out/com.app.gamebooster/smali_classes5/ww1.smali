.class public abstract Lww1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LcG1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LcG1;

    const-string v1, "[\\\\/%\"]"

    invoke-direct {v0, v1}, LcG1;-><init>(Ljava/lang/String;)V

    sput-object v0, Lww1;->a:LcG1;

    return-void
.end method
