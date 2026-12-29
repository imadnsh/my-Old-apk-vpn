.class public abstract Lio/sentry/util/o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lib;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lib;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, Lib;-><init>(I)V

    sput-object v0, Lio/sentry/util/o;->a:Lib;

    return-void
.end method

.method public static a()Lio/sentry/util/l;
    .locals 1

    sget-object v0, Lio/sentry/util/o;->a:Lib;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/util/l;

    return-object v0
.end method
