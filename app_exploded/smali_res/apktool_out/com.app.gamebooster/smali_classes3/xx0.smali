.class public abstract Lxx0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lp31;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lp31;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lp31;-><init>(I)V

    sput-object v0, Lxx0;->a:Lp31;

    return-void
.end method

.method public static final a()Lp31;
    .locals 1

    new-instance v0, Lp31;

    invoke-direct {v0}, Lp31;-><init>()V

    return-object v0
.end method
