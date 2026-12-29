.class public final Lio/sentry/k1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/q0;


# static fields
.field public static final b:Lio/sentry/k1;


# instance fields
.field public final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lio/sentry/k1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lio/sentry/k1;-><init>(I)V

    sput-object v0, Lio/sentry/k1;->b:Lio/sentry/k1;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lio/sentry/k1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/p3;Lio/sentry/L1;Lio/sentry/q3;Lio/sentry/o;)Lio/sentry/r0;
    .locals 1

    iget v0, p0, Lio/sentry/k1;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lio/sentry/d3;

    invoke-direct {v0, p1, p2, p3, p4}, Lio/sentry/d3;-><init>(Lio/sentry/p3;Lio/sentry/L1;Lio/sentry/q3;Lio/sentry/o;)V

    return-object v0

    :pswitch_0
    sget-object p1, Lio/sentry/l1;->a:Lio/sentry/l1;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
