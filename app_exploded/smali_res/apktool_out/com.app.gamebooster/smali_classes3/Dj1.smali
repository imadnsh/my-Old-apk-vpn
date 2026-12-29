.class public abstract LDj1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LYC;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LR71;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LR71;-><init>(I)V

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, LDj1;->a:LYC;

    return-void
.end method
