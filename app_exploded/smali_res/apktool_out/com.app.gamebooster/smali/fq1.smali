.class public final Lfq1;
.super Lgq1;
.source "SourceFile"


# static fields
.field public static final f:Lfq1;

.field public static final g:Lfq1;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, Lfq1;

    const/16 v1, 0x19

    invoke-direct {v0, v1}, LQF0;-><init>(I)V

    sput-object v0, Lfq1;->f:Lfq1;

    new-instance v0, Lfq1;

    invoke-direct {v0, v1}, LQF0;-><init>(I)V

    sput-object v0, Lfq1;->g:Lfq1;

    return-void
.end method
