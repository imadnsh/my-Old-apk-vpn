.class public final Lio/sentry/android/replay/z;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# static fields
.field public static final i:Lio/sentry/android/replay/z;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lio/sentry/android/replay/z;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LEI0;-><init>(I)V

    sput-object v0, Lio/sentry/android/replay/z;->i:Lio/sentry/android/replay/z;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Ljava/lang/String;

    check-cast p2, Ljava/lang/String;

    const-string v0, "<anonymous parameter 1>"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method
