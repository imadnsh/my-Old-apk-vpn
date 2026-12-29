.class public abstract Lio/sentry/react/p;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lre0;

.field public static b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lre0;

    const/4 v1, 0x1

    const/4 v2, 0x2

    const/16 v3, 0x33

    const/high16 v4, 0x3f400000    # 0.75f

    invoke-direct {v0, v3, v4, v1, v2}, Lre0;-><init>(IFZI)V

    sput-object v0, Lio/sentry/react/p;->a:Lre0;

    const/4 v0, 0x0

    sput-object v0, Lio/sentry/react/p;->b:Ljava/lang/String;

    return-void
.end method
