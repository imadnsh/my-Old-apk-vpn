.class public abstract Lr30;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F

.field public static final d:LSJ1;

.field public static final e:LSJ1;

.field public static final f:LSJ1;

.field public static final g:LSJ1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/4 v0, 0x0

    int-to-float v0, v0

    sput v0, Lr30;->a:F

    const/16 v0, 0x8

    int-to-float v0, v0

    const/16 v1, 0xc

    int-to-float v1, v1

    const/16 v2, 0x18

    int-to-float v2, v2

    sput v2, Lr30;->b:F

    const/16 v3, 0x3e7

    int-to-float v3, v3

    sput v3, Lr30;->c:F

    invoke-static {v0}, LTJ1;->a(F)LSJ1;

    move-result-object v0

    sput-object v0, Lr30;->d:LSJ1;

    invoke-static {v1}, LTJ1;->a(F)LSJ1;

    move-result-object v0

    sput-object v0, Lr30;->e:LSJ1;

    invoke-static {v2}, LTJ1;->a(F)LSJ1;

    move-result-object v0

    sput-object v0, Lr30;->f:LSJ1;

    invoke-static {v3}, LTJ1;->a(F)LSJ1;

    move-result-object v0

    sput-object v0, Lr30;->g:LSJ1;

    return-void
.end method
