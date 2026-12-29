.class public abstract Lgz1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LeZ;

.field public static final b:LeZ;

.field public static final c:LeZ;

.field public static final d:LeZ;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/16 v0, 0x27

    const/16 v1, 0xb0

    const/16 v2, 0x9c

    invoke-static {v2, v0, v1}, Landroid/graphics/Color;->rgb(III)I

    new-instance v0, LeZ;

    const/16 v1, 0x12

    invoke-direct {v0, v1}, LeZ;-><init>(I)V

    sput-object v0, Lgz1;->a:LeZ;

    new-instance v0, LeZ;

    invoke-direct {v0, v1}, LeZ;-><init>(I)V

    sput-object v0, Lgz1;->b:LeZ;

    new-instance v0, LeZ;

    const/16 v1, 0x80

    const/4 v2, 0x0

    invoke-static {v1, v2, v1}, Landroid/graphics/Color;->rgb(III)I

    const/16 v1, 0x12

    invoke-direct {v0, v1}, LeZ;-><init>(I)V

    sput-object v0, Lgz1;->c:LeZ;

    new-instance v0, LeZ;

    invoke-direct {v0, v1}, LeZ;-><init>(I)V

    sput-object v0, Lgz1;->d:LeZ;

    return-void
.end method
