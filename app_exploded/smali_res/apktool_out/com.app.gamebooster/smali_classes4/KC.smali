.class public abstract LKC;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LD02;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ly2;

    const/16 v1, 0xf

    invoke-direct {v0, v1}, Ly2;-><init>(I)V

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LKC;->a:LD02;

    return-void
.end method
