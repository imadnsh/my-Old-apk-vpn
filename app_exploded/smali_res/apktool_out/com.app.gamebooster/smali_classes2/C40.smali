.class public abstract LC40;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lv42;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ly2;

    const/16 v1, 0x18

    invoke-direct {v0, v1}, Ly2;-><init>(I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    sput-object v0, LC40;->a:Lv42;

    return-void
.end method
