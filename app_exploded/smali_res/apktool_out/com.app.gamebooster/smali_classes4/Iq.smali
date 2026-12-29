.class public final LIq;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic a:LIq;

.field public static final b:LMY1;

.field public static final c:LHq;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LIq;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LIq;->a:LIq;

    const/4 v0, 0x0

    const/4 v1, 0x7

    const/4 v2, 0x0

    invoke-static {v2, v1, v0}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object v0

    sput-object v0, LIq;->b:LMY1;

    new-instance v0, LHq;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LIq;->c:LHq;

    return-void
.end method
