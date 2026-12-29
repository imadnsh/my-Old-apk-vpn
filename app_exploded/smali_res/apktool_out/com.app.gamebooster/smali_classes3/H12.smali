.class public final LH12;
.super LI12;
.source "SourceFile"


# static fields
.field public static final f:LH12;

.field public static final g:LH12;

.field public static final h:LH12;

.field public static final i:LH12;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, LH12;

    const/16 v1, 0x19

    invoke-direct {v0, v1}, LQF0;-><init>(I)V

    sput-object v0, LH12;->f:LH12;

    new-instance v0, LH12;

    invoke-direct {v0, v1}, LQF0;-><init>(I)V

    sput-object v0, LH12;->g:LH12;

    new-instance v0, LH12;

    invoke-direct {v0, v1}, LQF0;-><init>(I)V

    sput-object v0, LH12;->h:LH12;

    new-instance v0, LH12;

    invoke-direct {v0, v1}, LQF0;-><init>(I)V

    sput-object v0, LH12;->i:LH12;

    return-void
.end method
