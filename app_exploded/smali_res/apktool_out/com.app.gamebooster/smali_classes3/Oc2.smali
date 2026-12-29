.class public final LOc2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LOc2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LOc2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LOc2;->a:LOc2;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;I)V
    .locals 0

    invoke-static {p1, p2}, Landroid/os/Trace;->beginAsyncSection(Ljava/lang/String;I)V

    return-void
.end method

.method public final b(Ljava/lang/String;I)V
    .locals 0

    invoke-static {p1, p2}, Landroid/os/Trace;->endAsyncSection(Ljava/lang/String;I)V

    return-void
.end method
