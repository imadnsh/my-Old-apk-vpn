.class public abstract LRC;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LD02;

.field public static final b:LD02;

.field public static final c:LYC;

.field public static final d:LD02;

.field public static final e:LD02;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LQC;->r:LQC;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LRC;->a:LD02;

    sget-object v0, LQ4;->I:LQ4;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LRC;->b:LD02;

    sget-object v0, LQC;->t:LQC;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, LRC;->c:LYC;

    sget-object v0, LQC;->k:LQC;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LRC;->d:LD02;

    sget-object v0, LQ4;->H:LQ4;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LRC;->e:LD02;

    return-void
.end method
