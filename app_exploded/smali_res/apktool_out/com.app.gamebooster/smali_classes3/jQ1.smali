.class public final synthetic LjQ1;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lte0;


# static fields
.field public static final b:LjQ1;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LjQ1;

    const-string v4, "isEnabled()Z"

    const/4 v5, 0x0

    const/4 v1, 0x0

    const-class v2, Lio/sentry/S1;

    const-string v3, "isEnabled"

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, LjQ1;->b:LjQ1;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->i()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
