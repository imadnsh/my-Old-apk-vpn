.class public final synthetic LVq0;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lte0;


# static fields
.field public static final synthetic b:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LVq0;

    const-string v4, "<init>()V"

    const/4 v5, 0x0

    const/4 v1, 0x0

    const-class v2, LCZ;

    const-string v3, "<init>"

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    new-instance v0, LCZ;

    invoke-direct {v0}, LCZ;-><init>()V

    return-object v0
.end method
